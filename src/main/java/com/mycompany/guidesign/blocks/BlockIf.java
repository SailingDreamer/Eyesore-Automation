/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guidesign.blocks;

/**
 *
 * @author nathan
 */

import java.awt.Color;
import java.awt.Robot;
import java.util.*;
import com.mycompany.guidesign.helpers.*;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Robot;
import java.io.Serializable;
import javax.swing.JLabel;

public class BlockIf extends BaseBlock implements Serializable{

	private Location location;
	private Color color;
	private BaseBlock ifTrue;
	private BaseBlock ifFalse;
        
        private JLabel hostLabel;
        
        public BlockIf() {
            this.location = null;
            this.color = null;
            this.ifTrue = null;
            this.ifFalse = null;
        }

	public BlockIf(Location location, Color color, BlockOperation ifTrue, BlockOperation ifFalse) {
		this.location = location;
		this.color = color;
		this.ifTrue = ifTrue;
		this.ifFalse = ifFalse;
	}
        
        public void moveRelativeToCurr(Dimension dimension) {
            Point point = this.hostLabel.getLocation();
            
            this.hostLabel.setBounds(point.x + dimension.width, point.y + dimension.height, this.hostLabel.getWidth(), this.hostLabel.getHeight());
            
            if (this.ifTrue != null) {
                this.ifTrue.moveRelativeToCurr(dimension);
            }
            
            if (this.ifFalse != null) {
                this.ifFalse.moveRelativeToCurr(dimension);
            }
        }
        
        public void updateDeletion(BaseBlock block) {
            if (this.ifTrue == block) {
                this.ifTrue = null;
            } else {
                if (this.ifTrue != null) {
                    this.ifTrue.updateDeletion(block);
                }
            }
            
            if (this.ifFalse == block) {
                this.ifFalse = null;
            } else {
                if (this.ifFalse != null) {
                    this.ifFalse.updateDeletion(block);
                }
            }
        }
        
        public void setJLabel(JLabel label) {
            this.hostLabel = label;
        }
        
        public JLabel getJLabel() {
            return this.hostLabel;
        }
        
        public void setLocation(Location location) {
		this.location = location;
	}
        
        public Location getLocation() {
		return this.location;
	}
        
        public void setColor(Color color) {
            this.color = color;
        }
        
        public Color getColor() {
            return this.color;
        }
        
        public void setIfTrue(BaseBlock operation) {
            this.ifTrue = operation;
        }
        
        public void setIfFalse(BaseBlock operation) {
            this.ifFalse = operation;
        }
        
	public void execute(Robot robot) {
            if (color == null) {
                ifBlockTrue(robot);
            } else {
		Color c = robot.getPixelColor(location.getX(), location.getY());
		if (c.equals(this.color)) {
			ifBlockTrue(robot);
		} else {
			ifBlockFalse(robot);
		}
            }
	}

	public String stringFormat() {
            if (color == null) {
                return "";
            } else {
		return "if (robot.getPixelColor(" + String.valueOf(location.getX()) + ", " + String.valueOf(location.getY())+ ")"
				+ ".equals(new Color("
                            + String.valueOf(this.color.getRed()) + ", "
				  	      	+ String.valueOf(this.color.getGreen()) + ", "
					      	+ String.valueOf(this.color.getBlue())
					    + "))"
			   + ") { \n "
			+ "	" + (this.ifTrue != null ? this.ifTrue.stringFormat() : "") + "\n"
			+ "}"
			+ " else { \n"
			+ "	" + (this.ifFalse != null ? this.ifFalse.stringFormat() : "") + "\n"
			+ "} \n";
            }
	}

	private void ifBlockTrue(Robot robot) {
            if (ifTrue != null) {
		this.ifTrue.execute(robot);
            }
	}

	private void ifBlockFalse(Robot robot) {
            if (ifFalse != null) {
		this.ifFalse.execute(robot);
            }
	}
}

