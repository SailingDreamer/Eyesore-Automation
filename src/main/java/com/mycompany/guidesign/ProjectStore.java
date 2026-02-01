/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guidesign;

import com.mycompany.guidesign.blocks.BaseBlock;
import java.io.Serializable;
import java.util.List;
import javax.swing.JLabel;

/**
 *
 * @author nathan
 */
public class ProjectStore implements Serializable {
    private String projectPath;
    
    public ProjectStore(String path) {
        this.projectPath = path;
    }
    
    
    public String getProjectPath() {
        return this.projectPath;
    }
    
    public void setProjectPath(String name) {
        this.projectPath = name;
    }
}
