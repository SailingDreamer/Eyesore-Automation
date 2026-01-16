/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guidesign.Listeners;

//import com.jnativehook.GlobalScreen;
//import com.jnativehook.keyboard.NativeKeyEvent;
//import org.jnativehook.keyboard.NativeKeyListener;
import com.github.kwhat.jnativehook.keyboard.*;
import com.mycompany.guidesign.blocks.*;
import java.util.*;

/**
 *
 * @author nathan
 */
public class KeyboardHook implements NativeKeyListener {
    
    String collectedTypes;
    
    public KeyboardHook() {
        this.collectedTypes = "";
    }
//    public KeyboardHook() {
//        this.collectedTypes = new Stack<String>();
//    }
    
    public void clear() {
        this.collectedTypes = "";
    }
    
    public String retreiveInfo() {
        String temp = this.collectedTypes;
        this.collectedTypes = "";
//        if (!temp.equals("")){
//            System.out.println("KILLL MEEEE " + temp);
//        }
        return temp;
    }
    
    @Override
    public void nativeKeyPressed(NativeKeyEvent e) {
        System.out.println("Key Pressed: " +
                NativeKeyEvent.getKeyText(e.getKeyCode()));
        
        String typedChar = NativeKeyEvent.getKeyText(e.getKeyCode());
        
        System.out.println("Key typed: " + typedChar);
        
        this.collectedTypes += typedChar;
    }

    @Override
    public void nativeKeyReleased(NativeKeyEvent e) {
        System.out.println("Key Released: " +
                NativeKeyEvent.getKeyText(e.getKeyCode()));
        
    }

    @Override
    public void nativeKeyTyped(NativeKeyEvent e) {
//        String typedChar = NativeKeyEvent.getKeyText(e.getKeyCode());
        
//        System.out.println("Key typed: " + typedChar);
//        
//        this.collectedTypes += typedChar;
    }
}
