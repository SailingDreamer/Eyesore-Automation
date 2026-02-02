/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guidesign.Extraneous;

import java.awt.FlowLayout;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

import java.awt.event.WindowEvent;
import java.awt.event.WindowAdapter;

import java.awt.Point;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.print.attribute.standard.Media;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

//org.openjfx

/**
 *
 * @author nathan
 */
public class YouAreAnIdiotVirus implements Runnable {
    int speed = 0;
    
    public List<JFrame> currentBoxes;
    public List<Point> currentBoxLocations; 
    public List<Float> currentBoxDerivative; 
    public List<Boolean> currentBoxFlipScreen;
    
    public int boxWidth = 400;
    public int boxHeight = 300;
    
    public int screenWidth = 0;
    public int screenHeight = 0;
    
    public YouAreAnIdiotVirus(int screenWidth, int screenHeight, int speed) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.speed = speed;
        this.currentBoxes = new ArrayList<JFrame>();
        this.currentBoxLocations = new ArrayList<Point>();
        this.currentBoxDerivative = new ArrayList<Float>();
        this.currentBoxFlipScreen = new ArrayList<Boolean>();
    }
    
    public void checkBoundsUpdate() {
        for (int i = 0; i < this.currentBoxDerivative.size(); i++) {
            Point location = this.currentBoxLocations.get(i);
            
            // top or bottom
            if (
                location.y <= 0 ||
                location.y + this.boxHeight >= this.screenHeight) {
                
                this.currentBoxDerivative.set(i, -this.currentBoxDerivative.get(i));
            }
            
            //either side
            if (location.x + this.boxWidth >= this.screenWidth ||
                       location.x <= 0) {
                currentBoxFlipScreen.set(i, !currentBoxFlipScreen.get(i));
            }
            
            
            //update representational position
            
            if (this.currentBoxFlipScreen.get(i)) {
                this.currentBoxLocations.get(i).x -= 23;
            } else {
                this.currentBoxLocations.get(i).x += 23;
            }
            
            this.currentBoxLocations.get(i).y +=  this.currentBoxDerivative.get(i)*23;
        }
    }
    
    public void updatePositions() {
        for (int i = 0; i < this.currentBoxDerivative.size(); i++) {
            this.currentBoxes.get(i).setLocation(this.currentBoxLocations.get(i));
        }
    }
    
    public void addNewWindow() {
        JFrame frame = new JFrame("You Are an Idiot");
        frame.setSize(this.boxWidth, this.boxHeight);
        frame.setLayout(new FlowLayout());
        
        
        BufferedImage img = null;
        try {
            img = ImageIO.read(new File("Resources/Images/YouAreAnIdiotImage.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        Image dimg = img.getScaledInstance(this.boxWidth, this.boxHeight,
        Image.SCALE_SMOOTH);
        
        
        ImageIcon icon = new ImageIcon(dimg);
//        ImageIcon icon = new ImageIcon("Resources/Images/YouAreAnIdiotImage.png");
        
        JLabel pictureLabel = new JLabel(icon);
        
        frame.add(pictureLabel);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Or DO_NOTHING_ON_CLOSE
        frame.setVisible(true);
        
        this.currentBoxes.add(frame);
        this.currentBoxLocations.add(new Point(10,10));
        this.currentBoxDerivative.add(-1.0f);
        this.currentBoxFlipScreen.add(false);
    }
    
    @Override
    public void run() {
        
        long past = System.currentTimeMillis();
        
        long i = 0;
        int a = 0;
        
        //run music continually
//        MusicPlayerVirus1 musicPlayer = new MusicPlayerVirus1("Resources/Records/virus.wav");
//        Thread musicThread = new Thread(musicPlayer);
//        musicThread.start();
        
        while (true) {
            
            if (i % 50 == 0 && a < 10) {
                MusicPlayerVirus1 musicPlayer = new MusicPlayerVirus1("Resources/Records/virus.wav");
                Thread musicThread = new Thread(musicPlayer);
                musicThread.start();
        
                addNewWindow();
                a++;
            }
            if (past + this.speed < System.currentTimeMillis()) {
                checkBoundsUpdate();
                updatePositions();
                
                past = System.currentTimeMillis();
            }
            
            try {
                Thread.sleep(20); // Pause for 1 second between windows
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            i++;
        }
    }
    
}
