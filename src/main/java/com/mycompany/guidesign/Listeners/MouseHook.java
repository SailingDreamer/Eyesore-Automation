/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guidesign.Listeners;

//import org.jnativehook.mouse.NativeMouseEvent;

import com.github.kwhat.jnativehook.mouse.*;
import com.mycompany.guidesign.helpers.*;
import com.mycompany.guidesign.blocks.*;
import com.mycompany.guidesign.enums.*;
import java.util.*;

//import org.jnativehook.mouse.NativeMouseListener;
//import org.jnativehook.mouse.NativeMouseMotionListener;

//import java.jnativehook.mouse.NativeMouseEvent;
//import org.jnativehook.mouse.NativeMouseListener;
//import org.jnativehook.mouse.NativeMouseMotionListener;
//
//import java.

/**
 *
 * @author nathan
 */
public class MouseHook implements NativeMouseListener, NativeMouseMotionListener {
    
    Stack<BlockInfoPoint> collectedLocations;
    
    public MouseHook() {
        this.collectedLocations = new Stack<BlockInfoPoint>();
    }
    
    public void clear() {
        this.collectedLocations = new Stack<BlockInfoPoint>();
    }
    
    public BlockInfoPoint retreiveInfo() {
        if (this.collectedLocations.isEmpty()) {
            return null;
        }
        return this.collectedLocations.pop();
    }
    
    @Override
    public void nativeMouseClicked(NativeMouseEvent e) {
        System.out.println("Mouse Clicked: " + e.getButton());
        
        ClickType type = ClickType.LEFT_CLICK;
        
        switch (e.getButton()) {
            case 1 -> type = ClickType.LEFT_CLICK;
            case 2 -> type = ClickType.RIGHT_CLICK;
            case 3 -> type = ClickType.CENTER_CLICK;
        }
        
        this.collectedLocations.push(new BlockInfoPoint(type, new Location(e.getX(), e.getY())));
    }

    @Override
    public void nativeMousePressed(NativeMouseEvent e) {
//        System.out.println("Mouse Pressed");
    }

    @Override
    public void nativeMouseReleased(NativeMouseEvent e) {
//        System.out.println("Mouse Released");
    }

    @Override
    public void nativeMouseMoved(NativeMouseEvent e) {
//        System.out.println("Mouse Moved: X=" + e.getX() + " Y=" + e.getY());
    }

    @Override
    public void nativeMouseDragged(NativeMouseEvent e) {
//        System.out.println("Mouse Dragged");
    }
}
