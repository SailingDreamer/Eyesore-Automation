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
import java.awt.Robot;
import java.io.Serializable;
import javax.swing.JLabel;




public class BlockWait extends BaseBlock implements Serializable {
    
        
        private int millisecondWait;
        
        private BaseBlock followingBlock;
        
        private JLabel hostLabel;
        
        public BlockWait() {
            this.millisecondWait = 0;
            this.followingBlock = null; 
            this.hostLabel = null;
        }
	
	public BlockWait(String typeInfo) {
//		this.typeInfo = typeInfo;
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
        
        public void setDelay(int delayms) {
            this.millisecondWait = delayms;
        }
        
        public int getDelay() {
            return this.millisecondWait;
        }
        
        public void setJLabel(JLabel label) {
            this.hostLabel = label;
        }
        
        public JLabel getJLabel() {
            return this.hostLabel;
        }
        
//        public void setTypeInfo(String typeInfo) {
//            this.typeInfo = typeInfo;
//        }
//        
//        public String getTypeInfo() {
//            return this.typeInfo;
//        }

	public void execute(Robot robot) {
            try {
                robot.delay(this.millisecondWait);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (this.followingBlock != null) {
                this.followingBlock.execute(robot);
            }
	}

	public String stringFormat() {
//            if (this.typeInfo == null) {
//                return "";
//            } else {
		return "robot.delay("
		     + String.valueOf(this.millisecondWait) 
		     + ");\n"
                     +  (this.followingBlock != null ? this.followingBlock.stringFormat() : "");
//            }
	}
}



