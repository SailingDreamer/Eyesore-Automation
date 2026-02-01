/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guidesign.blocks;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Robot;
import java.io.Serializable;
import javax.swing.JLabel;

/**
 *
 * @author nathan
 */
public class FunctionCall extends BaseBlock implements Serializable {
    
    private FunctionDeclaration declaration;
        
    private JLabel hostLabel;

    public FunctionCall() {
        this.declaration = null; 
        this.hostLabel = null;
    }

    public void moveRelativeToCurr(Dimension dimension) {
        Point point = this.hostLabel.getLocation();

        this.hostLabel.setBounds(point.x + dimension.width, point.y + dimension.height, this.hostLabel.getWidth(), this.hostLabel.getHeight());
    }

    public void updateDeletion(BaseBlock block) {}

    public void setJLabel(JLabel label) {
        this.hostLabel = label;
    }

    public JLabel getJLabel() {
        return this.hostLabel;
    }

    public void setAssignedDeclaration(FunctionDeclaration declaration) {
        this.declaration = declaration;
    }

    public void execute(Robot robot) {
        if (this.declaration != null) {
            this.declaration.execute(robot);
        }
    }

    public String stringFormat() {
        if (this.declaration != null) {
            return this.declaration.getFunctionName() + "()\n";
        }
        return "";
    }
}
