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
public class FunctionDeclaration extends BaseBlock implements Serializable {
    private BaseBlock followingBlock;
        
    private JLabel hostLabel;

    private String functionName;

    public FunctionDeclaration() {
        this.followingBlock = null; 
        this.hostLabel = null;
        this.functionName = "";
    }

    public void moveRelativeToCurr(Dimension dimension) {
        Point point = this.hostLabel.getLocation();

        this.hostLabel.setBounds(point.x + dimension.width, point.y + dimension.height, this.hostLabel.getWidth(), this.hostLabel.getHeight());

        if (this.followingBlock != null) {
            this.followingBlock.moveRelativeToCurr(dimension);
        }
    }

    public void updateDeletion(BaseBlock block) {
        if (this.followingBlock == block) {
            this.followingBlock = null;
        } else {
            if (this.followingBlock != null) {
                this.followingBlock.updateDeletion(block);
            }
        }
    }

    public void setFollowingBlock(BaseBlock followingBlock) {
        this.followingBlock = followingBlock;
    }

    public void setJLabel(JLabel label) {
        this.hostLabel = label;
    }

    public JLabel getJLabel() {
        return this.hostLabel;
    }

    public void setFunctionName(String name) {
        this.functionName = name;
    }

    public String getFunctionName() {
        return this.functionName;
    }

//        public void setTypeInfo(String typeInfo) {
//            this.typeInfo = typeInfo;
//        }
//        
//        public String getTypeInfo() {
//            return this.typeInfo;
//        }

    public void execute(Robot robot) {
        if (this.followingBlock != null) {
            this.followingBlock.execute(robot);
        }
    }

    public String stringFormat() {
        if (!this.functionName.isBlank()) {
            return "public void " + this.functionName + "() {"
                 + (this.followingBlock != null ? this.followingBlock.stringFormat() : "") 
                 + "}\n";
        } else {
            return "";
        }
    }
}
