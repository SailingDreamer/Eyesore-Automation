/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.guidesign;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author nathan
 */
public class GUIDesign {

    public static void main(String[] args) {
//        System.out.println("Hello World!");




        JFrame frame = new JFrame("Application Interface");
        NewJPanel panel = new NewJPanel();
        
        
        frame.setSize(1600, 700);
        frame.add(panel);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        frame.setVisible(true);
        
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                panel.saveDataWithCurrentFileName();
            }
        });
    }
}
