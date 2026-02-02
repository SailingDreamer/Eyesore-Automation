/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guidesign.Extraneous;

import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 *
 * @author nathan
 */
public class MusicPlayerVirus1 implements Runnable {
    String musicPath;
    
    public MusicPlayerVirus1(String path) {
        this.musicPath = path;
    }
    
    @Override
    public void run() {
        try {
            File soundFile = new File(this.musicPath);
            AudioInputStream ais = AudioSystem.getAudioInputStream(soundFile);

            Clip clip = AudioSystem.getClip();

            clip.open(ais);
            
            clip.loop(Clip.LOOP_CONTINUOUSLY);
//            while (true) {
//                clip.start();
//
//                Thread.sleep(clip.getMicrosecondLength() / 1000);
//            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
