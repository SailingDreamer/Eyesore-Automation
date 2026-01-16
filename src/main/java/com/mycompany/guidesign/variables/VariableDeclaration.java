/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guidesign.variables;


import java.awt.Robot;
import java.util.*;
import com.mycompany.guidesign.helpers.*;
import java.awt.Dimension;
import java.awt.Point;
import java.io.Serializable;
import javax.swing.JLabel;

import com.mycompany.guidesign.blocks.BaseBlock;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Robot;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;

public class VariableDeclaration extends BaseBlock implements Serializable {
	private List<BaseBlock> instructions;
	
        private JLabel hostLabel;
        
	public BlockOperation() {
		this.instructions = new ArrayList<BaseBlock>();
	}
        
        public BlockOperation(List<BaseBlock> instructions) {
		this.instructions = instructions;
	}
        
        public void moveRelativeToCurr(Dimension dimension) {
            Point point = this.hostLabel.getLocation();
            
            this.hostLabel.setBounds(point.x + dimension.width, point.y + dimension.height, this.hostLabel.getWidth(), this.hostLabel.getHeight());
            
            if(this.instructions != null) {
                for (BaseBlock instruction : this.instructions) {
                    instruction.moveRelativeToCurr(dimension);
                }
            }
        }
        
        public void updateDeletion(BaseBlock block) {
//           clearNullInstructions();
            
//           for (BaseBlock blockOffspring : this.instructions) {
//               if (blockOffspring == block) {
//                   this.instructions.remove(block);
//               } else {
//                   if (blockOffspring != null) {
//                    blockOffspring.updateDeletion(block);
//                   }
//               }
//           } 
            for (int i = this.instructions.size()-1; i >= 0; i--) {
                BaseBlock blockOffspring = this.instructions.get(i);
                if (blockOffspring == block) {
                    this.instructions.remove(block);
                } else {
                    if (blockOffspring != null) {
                     blockOffspring.updateDeletion(block);
                    }
               }
           }
        } 
        
        public void clearNullInstructions() {
            for (int i = this.instructions.size()-1; i >= 0; i--) {
                BaseBlock blockOffspring = this.instructions.get(i);
//                System.out.println(block);
//                System.out.println(block.getJLabel());
                if (blockOffspring == null) {
                    System.out.println("removing null block");
                    this.instructions.remove(blockOffspring);
                }
            }
        }
        
        private int orderingPositionInArrForNextOperation(JLabel labelToBePlaced) {
            if (this.instructions.isEmpty()) {
                return 0;
            }
            
            int minimumDisplacement = 100000;
//            BaseBlock closestBlock = null;
            int closestArrLocation = 0;
            
            for (int i = 0; i < this.instructions.size(); i++) {
                BaseBlock block = this.instructions.get(i);
                JLabel label = block.getJLabel();
                
                int iterationLabelPositionX = label.getLocation().x - labelToBePlaced.getLocation().x;
                
                if (iterationLabelPositionX >= 0) {
                    int iterationLabelDisplacementX = Math.abs(iterationLabelPositionX);
                    if (iterationLabelDisplacementX < minimumDisplacement) {
                        minimumDisplacement = iterationLabelDisplacementX;
                        closestArrLocation = i;
                    }
                }
            }
            
            return closestArrLocation;
        }
        
        private void repositionOffshootBlocks() {
            int totalOffshootWidth = 110 * this.instructions.size()-1;
            if (totalOffshootWidth < 0) {
                totalOffshootWidth= 0;
            }
            Point hostLocation = this.hostLabel.getLocation();
                   
            System.out.println(this.instructions.size());
            
            for (int i = 0; i < this.instructions.size(); i++) {
                BaseBlock block = this.instructions.get(i);
                JLabel label = block.getJLabel();
                
                Point currentLabelPosition = label.getLocation();
                
//                Point desiredLabelPosition = new Point(hostLocation.x+(110*i) - (this.instructions.size() != 1 ? (totalOffshootWidth/2) : 0), hostLocation.y+110);
                Point desiredLabelPosition = new Point(hostLocation.x+(110*(i-(1))) - (totalOffshootWidth/2), hostLocation.y+120);

//                label.setBounds(hostLocation.x+90*i - (totalOffshootWidth/2), hostLocation.y-110, label.getWidth(), label.getHeight());
//                System.out.println("-----------------------------");
//                System.out.println(desiredLabelPosition.x);
//                System.out.println(desiredLabelPosition.y);
//                System.out.println(currentLabelPosition.x-desiredLabelPosition.x);
//                System.out.println(currentLabelPosition.y-desiredLabelPosition.y);
                //update all children with relative point information
                block.moveRelativeToCurr(new Dimension(desiredLabelPosition.x-currentLabelPosition.x, desiredLabelPosition.y-currentLabelPosition.y));
            }
        }
        
        public void addOtherBlock(BaseBlock other) {
            //place baseblock in correct ordering position based on the positioning of the other jlabels in set 'instructions'
//            clearNullInstructions();
            this.instructions.add(orderingPositionInArrForNextOperation(other.getJLabel()), other);
            repositionOffshootBlocks();
            clearNullInstructions();
        }
        
        public List<BaseBlock> getStorageArray() {
            return this.instructions;
        }
        
        public void setJLabel(JLabel label) {
            this.hostLabel = label;
        }
        
        public JLabel getJLabel() {
            return this.hostLabel;
        }
	
	public void execute(Robot robot) {
            if (this.instructions != null) {
		for (BaseBlock point : this.instructions) {
			point.execute(robot);
		}
            }
	}
	
	public String stringFormat() {
            String rawCumulation = "";
                
            if (this.instructions != null) {
                for (BaseBlock point : this.instructions) {
                        rawCumulation += point.stringFormat();
                }
            }

            return rawCumulation;
	}
}

