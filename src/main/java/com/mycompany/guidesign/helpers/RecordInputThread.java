/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guidesign.helpers;

import com.mycompany.guidesign.Listeners.HookSetup;
import com.mycompany.guidesign.Listeners.KeyboardHook;
import com.mycompany.guidesign.Listeners.MouseHook;
import com.github.kwhat.jnativehook.*;
import com.mycompany.guidesign.blocks.*;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Robot;
import java.awt.Toolkit;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JWindow;
import javax.swing.SwingConstants;
import com.mycompany.guidesign.NewJPanel;
/**
 *
 * @author nathan
 */
public class RecordInputThread extends Thread{
    private boolean continueRecordingThread;
    private BaseBlock mainStartingBlock; 
    private Robot robot;
    
    private JWindow window;
    
    public RecordInputThread(BaseBlock block, Robot robot) {
        this.continueRecordingThread = true;
        this.mainStartingBlock = block;
        this.robot = robot;
    }
    
    public void clearHooks() {
        NewJPanel.mouseHook.clear();
        NewJPanel.keyboardHook.clear();
    }
    
    public BaseBlock collectRecordingOutput() {
        return this.mainStartingBlock;
    }
    
    public void end() {
        this.continueRecordingThread = false;
    }
    
    public void run() {
                
        if (NewJPanel.mouseHook == null || NewJPanel.keyboardHook == null) {
            NewJPanel.mouseHook = new MouseHook();
            NewJPanel.keyboardHook = new KeyboardHook();
            System.out.println("check 1");
        }
        
        MouseHook mouseHook = NewJPanel.mouseHook;
        KeyboardHook keyboardHook = NewJPanel.keyboardHook;
        
        if (!GlobalScreen.isNativeHookRegistered()) {
            try {
    //            HookSetup.disableLogging();

                GlobalScreen.registerNativeHook();
                
                GlobalScreen.addNativeMouseListener(NewJPanel.mouseHook);
                GlobalScreen.addNativeKeyListener(NewJPanel.keyboardHook);
                
    //            GlobalScreen.addNativeMouseMotionListener(mouseHook);
                
                System.out.println("Listening for keyboard and mouse input...");
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        
        clearHooks();
        
        // Start the popup recording window
        showRecordingPopup();
        
        //specialized instance logic
        if (this.mainStartingBlock instanceof BlockIf) {
            BlockInfoPoint point = mouseHook.retreiveInfo();
            while (point == null) {
                point = mouseHook.retreiveInfo();
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("---------------------------");
            //Casting to if type to support methods
            BlockIf mainStartingIfBlock = (BlockIf) this.mainStartingBlock;
            
            //setting if type's location
            Location clickedPoint = point.getLocation();
            mainStartingIfBlock.setLocation(clickedPoint);
            
            //setting if type's color
            mainStartingIfBlock.setColor(this.robot.getPixelColor(clickedPoint.getX(), clickedPoint.getY()));
            
        } else if (this.mainStartingBlock instanceof BlockInfoPoint) {
            BlockInfoPoint point = mouseHook.retreiveInfo();
            System.out.println(point);
            while (point == null) {
                point = mouseHook.retreiveInfo();
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("---------------------------");
            
            //Casting to if type to support methods
            BlockInfoPoint mainStartingInfoPointBlock = (BlockInfoPoint) this.mainStartingBlock;
            
            //Set location
            mainStartingInfoPointBlock.setLocation(point.getLocation());
            
            //Set clicktype
            mainStartingInfoPointBlock.setClickType(point.getClickType());
            
        } else if (this.mainStartingBlock instanceof BlockTypePoint) {
//            BlockTypePoint typePoint = keyboardHook.retreiveInfo();
            String rawCumulation = "";
            
            //changed from retreiving user info to ending (individual characters will trigger retreive info)
            while(this.continueRecordingThread) {
                rawCumulation += keyboardHook.retreiveInfo();
//                System.out.println(rawCumulation);
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            
            //casting to blocktypepoint
            BlockTypePoint mainStartingTypePoint = (BlockTypePoint) this.mainStartingBlock;
            
            mainStartingTypePoint.setTypeInfo(rawCumulation);
            
        } else {
//            try {
//                GlobalScreen.removeNativeKeyListener(keyboardHook);
//                GlobalScreen.removeNativeMouseListener(mouseHook);
//            
//                GlobalScreen.unregisterNativeHook();
//            } catch (NativeHookException e) {
//                e.printStackTrace();
//            }        
            collectRecordingOutput();
            
            clearHooks();
            
            throw new IllegalStateException("Input type for thread not supported");
        }



//        try {
//            Thread.sleep(10);
//        } catch (InterruptedException e) {
//            System.out.println(e.toString());
//        }
//        
//        GlobalScreen.removeNativeKeyListener(keyboardHook);
//        GlobalScreen.removeNativeMouseListener(mouseHook);
            
        //clean up
//        try {
//            
//            GlobalScreen.unregisterNativeHook();
//            System.out.println("things are working");
//            GlobalScreen.removeNativeKeyListener(mouseHook);
//        } catch (NativeHookException e) {
//            e.printStackTrace();
//        }        
        collectRecordingOutput();
        
        clearHooks();
        
        disposeRecordingPopup();
    }
    
    public void showRecordingPopup() {
        this.window = new JWindow();
        
        window.setSize(100, 50);
        window.setAlwaysOnTop(true);

        // Center on screen
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        window.setLocation(
                (screen.width - window.getWidth()) / 2,
                (screen.height - window.getHeight()) / 2
        );

        JLabel label = new JLabel("● Recording", SwingConstants.CENTER);
        label.setForeground(Color.RED);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        window.add(label);

        window.setVisible(true);

        // Close after 2 seconds
//        Timer timer = new Timer(2000, e -> window.dispose());
//        timer.setRepeats(false);
//        timer.start();
    }
    
    public void disposeRecordingPopup() {
        if (this.window != null) {
            this.window.dispose();
            this.window = null;
        }
    }
}
