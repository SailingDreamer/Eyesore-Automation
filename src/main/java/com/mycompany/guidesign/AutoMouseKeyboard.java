import java.awt.Robot;
import java.awt.AWTException;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;


public class AutoMouseKeyboard {

//    public static void main(String[] args) {
//        try {
//            Robot robot = new Robot();
//
//            // Small delay so you can switch to the target window
//            robot.delay(3000);
//
//            // Move mouse
//            robot.mouseMove(600, 400);
//            robot.delay(500);
//            // Left click
//            leftClick(robot);
//            robot.delay(500);
//
//            // Right click
//            // rightClick(robot);
//            // robot.delay(500);
//
//            // Type text
//            typeString(robot, "Hello World!");
//            robot.delay(500);
//
//            // Press Enter
//            robot.keyPress(KeyEvent.VK_ENTER);
//            robot.keyRelease(KeyEvent.VK_ENTER);
//
//        } catch (AWTException e) {
//            e.printStackTrace();
//        }
//    }
//
//    // ---------- Mouse Click Methods ----------
//    private static void leftClick(Robot robot) {
//        robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
//        robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
//    }
//
//    private static void rightClick(Robot robot) {
//        robot.mousePress(InputEvent.BUTTON3_DOWN_MASK);
//        robot.mouseRelease(InputEvent.BUTTON3_DOWN_MASK);
//    }
//
//    // ---------- Typing Method ----------
//    private static void typeString(Robot robot, String text) {
//        for (char c : text.toCharArray()) {
//            typeChar(robot, c);
//            robot.delay(1);
//        }
//    }
//
//    private static void typeChar(Robot robot, char c) {
//        if (Character.isUpperCase(c)) {
//            robot.keyPress(KeyEvent.VK_SHIFT);
//        }
//
//        int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
//        if (keyCode == KeyEvent.VK_UNDEFINED) return;
//
//        robot.keyPress(keyCode);
//        robot.keyRelease(keyCode);
//
//        if (Character.isUpperCase(c)) {
//            robot.keyRelease(KeyEvent.VK_SHIFT);
//        }
//    }
}
