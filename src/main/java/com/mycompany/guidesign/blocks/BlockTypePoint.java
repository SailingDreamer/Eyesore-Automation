/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.guidesign.blocks;

/**
 *
 * @author nathan
 */

import java.awt.Robot;

//import com.mycompany.guidesign.enums.*;
import com.mycompany.guidesign.helpers.*;
import java.awt.Dimension;
import java.awt.Point;
import java.io.Serializable;
import javax.swing.JLabel;

public class BlockTypePoint extends BaseBlock implements Serializable {
    
        private String typeInfo;
        
        private JLabel hostLabel;
        
        public BlockTypePoint() {
            this.typeInfo = null;
        }
	
	public BlockTypePoint(String typeInfo) {
		this.typeInfo = typeInfo;
	}
        
        public void moveRelativeToCurr(Dimension dimension) {
            Point point = this.hostLabel.getLocation();
            
            this.hostLabel.setBounds(point.x + dimension.width, point.y + dimension.height, this.hostLabel.getWidth(), this.hostLabel.getHeight());
        }
        
        public void updateDeletion(BaseBlock block) {
            return;
        }
        
        public void setJLabel(JLabel label) {
            this.hostLabel = label;
        }
        
        public JLabel getJLabel() {
            return this.hostLabel;
        }
        
        public void setTypeInfo(String typeInfo) {
            this.typeInfo = typeInfo;
        }
        
        public String getTypeInfo() {
            return this.typeInfo;
        }

	public void execute(Robot robot) {
		MouseKeyboardHelper.typeString(robot, this.typeInfo);
	}

	public String stringFormat() {
            if (this.typeInfo == null) {
                return "";
            } else {
		return "MouseKeyboardHelper.typeString(" 
		     + "robot,\""
		     + typeInfo
		     + "\");\n";
            }
	}
}


