/*
===========================================
 Simple Cross-Platform Window Command Engine
 Single-file, no external packages needed
===========================================

User Variables (edit below):
  WINDOW_WIDTH        : Width of each window
  WINDOW_HEIGHT       : Height of each window
  TITLE               : Window title (same for all)
  WINDOW_CLOSABLE     : If false, user cannot close via X button
  DRAW_UI             : If true, draws a simple red box in each window
  STARTUP_WINDOWS     : How many windows open at program start
  BOX_SIZE            : Size of the red box (UI only, not window)
  SPEED               : Movement speed factor
  TICK_COMMAND        : Command executed each frame for each window
  ON_OPEN             : Command executed when a window is created
  ON_CLOSE            : Command executed when a window is closed

Tick Commands (TICK_COMMAND):
  "move-dvd"          : Move window like a DVD logo bouncing around screen
  "move random"       : Teleport window to random positions on screen
  "move(x,y)"         : Move window to absolute coordinates (x,y)
  "none"              : Do nothing

Window Commands (usable in TICK_COMMAND, ON_OPEN, ON_CLOSE):
  "close window"      : Close this window
  "open_new(N)"       : Open N new windows immediately (same settings)

Notes:
  - All commands are simple strings, no scripting language.
  - Commands affect the actual OS window (position, open/close).
  - Multiple windows can exist simultaneously and update independently.
*/

#include <iostream>
#include <string>
#include <vector>
#include <chrono>
#include <thread>
#include <cstdlib>
#include <ctime>


int WINDOW_WIDTH = 800;
int WINDOW_HEIGHT = 600;
const char* TITLE = "My Command Window";

bool WINDOW_CLOSABLE = false;
bool DRAW_UI = true;
int  STARTUP_WINDOWS = 2;

int BOX_SIZE = 50;
int SPEED = 4;

std::string TICK_COMMAND = "move random"; 
std::string ON_OPEN = "none";      
std::string ON_CLOSE = "open_new(2)";    


#ifdef _WIN32
#define OS_WINDOWS
#include <windows.h>
#undef max
#undef min
#else
#define OS_LINUX
#include <X11/Xlib.h>
#include <X11/Xutil.h>
#endif

struct WindowInstance {
    int id;
    int x;
    int y;
    int vx;
    int vy;
    bool alive; 
#ifdef OS_WINDOWS
    HWND hwnd;
#else
    Window win;
#endif
};

std::vector<WindowInstance> g_windows;
bool g_running = true;

#ifdef OS_LINUX
Display* g_display = nullptr;
GC g_gc;
int g_screen = 0;
#endif

int g_screenWidth = 0;
int g_screenHeight = 0;
int g_nextId = 1;


bool starts_with(const std::string& s, const std::string& p) {
    return s.rfind(p, 0) == 0;
}

int parse_int(const std::string& s, size_t pos, int def) {
    try {
        return std::stoi(s.substr(pos));
    }
    catch (...) {
        return def;
    }
}


bool parse_move_xy(const std::string& cmd, int& outX, int& outY) {
    if (!starts_with(cmd, "move(")) return false;
    size_t comma = cmd.find(',', 5);
    size_t close = cmd.find(')', 5);
    if (comma == std::string::npos || close == std::string::npos || comma > close) return false;
    try {
        int x = std::stoi(cmd.substr(5, comma - 5));
        int y = std::stoi(cmd.substr(comma + 1, close - comma - 1));
        outX = x;
        outY = y;
        return true;
    }
    catch (...) {
        return false;
    }
}


bool parse_open_new(const std::string& cmd, int& outN) {
    if (!starts_with(cmd, "open_new(")) return false;
    size_t close = cmd.find(')', 9);
    if (close == std::string::npos) return false;
    try {
        int n = std::stoi(cmd.substr(9, close - 9));
        outN = n;
        return true;
    }
    catch (...) {
        return false;
    }
}

#ifdef OS_WINDOWS

std::wstring to_wide(const std::string& s) {
    int len = MultiByteToWideChar(CP_UTF8, 0, s.c_str(), -1, NULL, 0);
    std::wstring ws(len, L'\0');
    MultiByteToWideChar(CP_UTF8, 0, s.c_str(), -1, &ws[0], len);
    if (!ws.empty() && ws.back() == L'\0') ws.pop_back();
    return ws;
}

std::wstring to_wide_c(const char* s) {
    if (!s) return L"";
    int len = MultiByteToWideChar(CP_UTF8, 0, s, -1, NULL, 0);
    std::wstring ws(len, L'\0');
    MultiByteToWideChar(CP_UTF8, 0, s, -1, &ws[0], len);
    if (!ws.empty() && ws.back() == L'\0') ws.pop_back();
    return ws;
}

#endif


void execute_command(const std::string& cmd, WindowInstance* w);

#ifdef OS_WINDOWS
LRESULT CALLBACK WndProc(HWND hwnd, UINT msg, WPARAM wParam, LPARAM lParam) {
    switch (msg) {
    case WM_CLOSE:
        if (!WINDOW_CLOSABLE) return 0;
        DestroyWindow(hwnd);
        return 0;
    case WM_DESTROY:
        return 0;
    default:
        return DefWindowProc(hwnd, msg, wParam, lParam);
    }
}
#endif


#ifdef OS_WINDOWS

void update_screen_size() {
    g_screenWidth = GetSystemMetrics(SM_CXSCREEN);
    g_screenHeight = GetSystemMetrics(SM_CYSCREEN);
}

void platform_destroy_window(WindowInstance& w) {
    if (w.hwnd) DestroyWindow(w.hwnd);
    w.alive = false;
}

void platform_move_window(WindowInstance& w, int x, int y) {
    w.x = x;
    w.y = y;
    SetWindowPos(w.hwnd, NULL, x, y, 0, 0, SWP_NOSIZE | SWP_NOZORDER);
}

WindowInstance create_window_instance() {
    HINSTANCE inst = GetModuleHandle(NULL);
    static bool classRegistered = false;
    if (!classRegistered) {
        WNDCLASS wc = {};
        wc.lpfnWndProc = WndProc;
        wc.hInstance = inst;
        wc.lpszClassName = L"CmdWinClass";
        RegisterClass(&wc);
        classRegistered = true;
    }

    std::wstring wtitle = to_wide_c(TITLE);
    HWND hwnd = CreateWindowEx(
        0,
        L"CmdWinClass",
        wtitle.c_str(),
        WS_OVERLAPPEDWINDOW,
        CW_USEDEFAULT, CW_USEDEFAULT,
        WINDOW_WIDTH, WINDOW_HEIGHT,
        NULL, NULL, inst, NULL
    );

    ShowWindow(hwnd, SW_SHOW);

    RECT r;
    GetWindowRect(hwnd, &r);

    WindowInstance win;
    win.id = g_nextId++;
    win.hwnd = hwnd;
    win.x = r.left;
    win.y = r.top;
    win.vx = (rand() % 2 == 0) ? 1 : -1;
    win.vy = (rand() % 2 == 0) ? 1 : -1;
    win.alive = true;
    return win;
}

#else 

void update_screen_size() {
    if (!g_display) return;
    g_screenWidth = DisplayWidth(g_display, g_screen);
    g_screenHeight = DisplayHeight(g_display, g_screen);
}

void platform_destroy_window(WindowInstance& w) {
    if (g_display && w.win) XDestroyWindow(g_display, w.win);
    w.alive = false;
}

void platform_move_window(WindowInstance& w, int x, int y) {
    w.x = x;
    w.y = y;
    if (g_display) XMoveWindow(g_display, w.win, x, y);
}

WindowInstance create_window_instance() {
    int x = 10 + (int)g_windows.size() * 40;
    int y = 10 + (int)g_windows.size() * 40;

    Window win = XCreateSimpleWindow(
        g_display,
        RootWindow(g_display, g_screen),
        x, y,
        WINDOW_WIDTH, WINDOW_HEIGHT,
        1,
        BlackPixel(g_display, g_screen),
        WhitePixel(g_display, g_screen)
    );

    XStoreName(g_display, win, TITLE);
    XSelectInput(g_display, win, ExposureMask | StructureNotifyMask);
    XMapWindow(g_display, win);

    WindowInstance inst;
    inst.id = g_nextId++;
    inst.win = win;
    inst.x = x;
    inst.y = y;
    inst.vx = (rand() % 2 == 0) ? 1 : -1;
    inst.vy = (rand() % 2 == 0) ? 1 : -1;
    inst.alive = true;
    return inst;
}

#endif


void open_new_windows(int count) {
    for (int i = 0; i < count; ++i) {
        WindowInstance w = create_window_instance();
        g_windows.push_back(w);
        if (ON_OPEN != "none") execute_command(ON_OPEN, &g_windows.back());
    }
}

void execute_command(const std::string& cmd, WindowInstance* w) {
    if (cmd == "none" || cmd.empty()) return;

    if (cmd == "close window") {
        if (w) platform_destroy_window(*w);
        return;
    }

    int n = 0;
    if (parse_open_new(cmd, n)) {
        if (n > 0) open_new_windows(n);
        return;
    }

    if (starts_with(cmd, "move(")) {
        int x, y;
        if (w && parse_move_xy(cmd, x, y)) {
            platform_move_window(*w, x, y);
        }
        return;
    }

    
}


void tick_window(WindowInstance& w) {
    if (!w.alive) return;

    if (TICK_COMMAND == "move random") {
        int maxX = std::max(0, g_screenWidth - WINDOW_WIDTH);
        int maxY = std::max(0, g_screenHeight - WINDOW_HEIGHT);
        int nx = rand() % (maxX + 1);
        int ny = rand() % (maxY + 1);
        platform_move_window(w, nx, ny);
    }
    else if (TICK_COMMAND == "move-dvd") {
        int nx = w.x + w.vx * SPEED;
        int ny = w.y + w.vy * SPEED;

        if (nx < 0 || nx + WINDOW_WIDTH > g_screenWidth) {
            w.vx *= -1;
            nx = w.x + w.vx * SPEED;
        }
        if (ny < 0 || ny + WINDOW_HEIGHT > g_screenHeight) {
            w.vy *= -1;
            ny = w.y + w.vy * SPEED;
        }

        platform_move_window(w, nx, ny);
    }
    else if (starts_with(TICK_COMMAND, "move(")) {
        int x, y;
        if (parse_move_xy(TICK_COMMAND, x, y)) {
            platform_move_window(w, x, y);
        }
    }
    else if (TICK_COMMAND == "close window") {
        platform_destroy_window(w);
    }
    else if (starts_with(TICK_COMMAND, "open_new(")) {
        int n;
        if (parse_open_new(TICK_COMMAND, n) && n > 0) {
            open_new_windows(n);
        }
    }
}


#ifdef OS_WINDOWS
void draw_window_ui(WindowInstance& w) {
    if (!DRAW_UI || !w.alive) return;
    HDC hdc = GetDC(w.hwnd);
    RECT rect;
    GetClientRect(w.hwnd, &rect);
    HBRUSH bg = CreateSolidBrush(RGB(20, 20, 20));
    FillRect(hdc, &rect, bg);
    DeleteObject(bg);

    HBRUSH box = CreateSolidBrush(RGB(200, 50, 50));
    int cx = (rect.right - rect.left - BOX_SIZE) / 2;
    int cy = (rect.bottom - rect.top - BOX_SIZE) / 2;
    RECT r{ cx, cy, cx + BOX_SIZE, cy + BOX_SIZE };
    FillRect(hdc, &r, box);
    DeleteObject(box);
    ReleaseDC(w.hwnd, hdc);
}
#else
void draw_window_ui(WindowInstance& w) {
    if (!DRAW_UI || !w.alive || !g_display) return;
    XSetForeground(g_display, g_gc, 0x202020);
    XFillRectangle(g_display, w.win, g_gc, 0, 0, WINDOW_WIDTH, WINDOW_HEIGHT);
    XSetForeground(g_display, g_gc, 0xCC3333);
    int cx = (WINDOW_WIDTH - BOX_SIZE) / 2;
    int cy = (WINDOW_HEIGHT - BOX_SIZE) / 2;
    XFillRectangle(g_display, w.win, g_gc, cx, cy, BOX_SIZE, BOX_SIZE);
}
#endif


#ifdef OS_WINDOWS

int main() {
    srand((unsigned)time(nullptr));
    update_screen_size();
    open_new_windows(STARTUP_WINDOWS);

    while (g_running) {
        MSG msg;
        while (PeekMessage(&msg, NULL, 0, 0, PM_REMOVE)) {
            if (msg.message == WM_QUIT) {
                g_running = false;
            }
            TranslateMessage(&msg);
            DispatchMessage(&msg);
        }

        for (auto& w : g_windows) {
            if (!IsWindow(w.hwnd)) w.alive = false;
        }

        bool anyAlive = false;
        for (auto& w : g_windows) {
            if (w.alive) {
                anyAlive = true;
                tick_window(w);
                draw_window_ui(w);
            }
            else {
                if (ON_CLOSE != "none") execute_command(ON_CLOSE, &w);
            }
        }

        if (!anyAlive) g_running = false;
        std::this_thread::sleep_for(std::chrono::milliseconds(16));
    }

    return 0;
}

#else

int main() {
    srand((unsigned)time(nullptr));
    g_display = XOpenDisplay(NULL);
    if (!g_display) {
        std::cout << "Failed to open X11 display\n";
        return 1;
    }

    g_screen = DefaultScreen(g_display);
    g_gc = XCreateGC(g_display, RootWindow(g_display, g_screen), 0, NULL);
    update_screen_size();

    open_new_windows(STARTUP_WINDOWS);

    while (g_running) {
        while (XPending(g_display)) {
            XEvent e;
            XNextEvent(g_display, &e);

            if (e.type == DestroyNotify) {
                Window destroyed = e.xdestroywindow.window;
                for (auto& w : g_windows) {
                    if (w.win == destroyed) {
                        if (WINDOW_CLOSABLE) {
                            w.alive = false;
                            if (ON_CLOSE != "none") execute_command(ON_CLOSE, &w);
                        }
                        else {
                            w.alive = true;
                        }
                    }
                }
            }
        }

        bool anyAlive = false;
        for (auto& w : g_windows) {
            if (w.alive) {
                anyAlive = true;
                tick_window(w);
                draw_window_ui(w);
            }
        }

        if (!anyAlive) g_running = false;
        XFlush(g_display);
        std::this_thread::sleep_for(std::chrono::milliseconds(16));
    }

    XFreeGC(g_display, g_gc);
    XCloseDisplay(g_display);
    return 0;
}

#endif