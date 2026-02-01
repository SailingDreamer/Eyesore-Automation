/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guidesign.blocks;

import com.mycompany.guidesign.NewJPanel;
import com.mycompany.guidesign.enums.VariableType;
import java.awt.Robot;
import java.util.*;
import com.mycompany.guidesign.helpers.*;
import com.mycompany.guidesign.variables.VariableDeclaration;
import java.awt.Dimension;
import java.awt.Point;
import java.io.Serializable;
import javax.swing.JLabel;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

//script manager

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

public class BlockWhile extends BaseBlock implements Serializable {
	private List<BaseBlock> instructions;
	
        private JLabel hostLabel;
        
        private String rawOperation;
        
	public BlockWhile() {
            this.instructions = new ArrayList<BaseBlock>();
	}
        
        public BlockWhile(List<BaseBlock> instructions) {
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
        
        
        public void setRawOperation(String raw) {
            this.rawOperation = raw;
        }
        
        public String getRawOperation() {
            return this.rawOperation;
        }
        
//        public boolean markupRecursive(List<String> arr) {
//            String data = "";
//            
//            for (int i = 0; i < arr.size(); i++) {
//                String element = arr.get(i);
//                boolean output = false;
//                
//                if (element.equals(")")) {
//                    
//                    
//                    for (int a = 0; a < data.length(); a++) {
//                        
//                    }
//                    
//                    return true;
//                } else if (element.equals("(")) {
//                    output = markupRecursive(arr.subList(i, arr.size()-1));
//                } else {
//                    data += element;
//                }
//            }
//        }
        
        public boolean reverseMarkupWhile(String input) {
            
//            import com.github.kwhat.jnativehook.keyboard.*;
            
            
            //extract value (variable name) between two $ characters
//            String patternString = "\\$(.*?)\\$";
//                
//            Pattern pattern = Pattern.compile(patternString);
//            Matcher matcher = pattern.matcher(input);
//
//            List<String> results = new ArrayList<>();
//
//            // Find all occurrences
//            while (matcher.find()) {
//                // Group 1 contains the text within the parentheses (the captured content)
//                results.add(matcher.group(1)); 
//            }

            //decrypt input variables
            
            String functionalScript = input;
            
            try {
                for (int i = 0; i < functionalScript.length(); i++) {
                    char current = functionalScript.charAt(i);
                    if (current == '$') {
                        int variableNameSize = 0;
                        
                        for (int a = 1; a < functionalScript.length()-i; a++) {
                            if (functionalScript.charAt(a+i) == '$') {
                                variableNameSize = a;
                            }
                        }
                        
                        System.out.println("SEARCHING STRING:");
                        System.out.println(functionalScript);
                        
                        if (variableNameSize < 2) {
                            throw new IllegalArgumentException("VariableName not specified and/or ending '$' not specified");
                        }
                        
                        //collecting variable name
                        String name = functionalScript.substring(i+1, variableNameSize);
                        
                        System.out.println("VAR NAME:");
                        System.out.println(name);
                        
                        String valueToInsert = "";
                        
                        for (VariableDeclaration variable : NewJPanel.getDeclaredVariables()) {
//                            if (baseBlock instanceof VariableDeclaration) {
//                            VariableDeclaration variable = (VariableDeclaration) baseBlock;
                            
//                            System.out.println(name);
//                            System.out.println(variable.getName());
                                    
                            if (variable.getName().equals(name)) {
                                switch (variable.getDataType()) {
                                    case VariableType.UNKNOWN:
                                        throw new IllegalArgumentException("Variable in while loop condition cannot be of type UNKNOWN");
                                    case VariableType.BOOLEAN:
                                        if (Boolean.parseBoolean((String) variable.getData())) {
                                            valueToInsert = "true";
                                        } else {
                                            valueToInsert = "false";
                                        }
                                    case VariableType.INTEGER:
                                        valueToInsert = String.valueOf(variable.getData());
                                    case VariableType.STRING:
                                        valueToInsert = "\""+ String.valueOf(variable.getData()) + "\"";

                                }
                            }
//                            }
                        }
                        
                        if (valueToInsert.equals("")) {
                            throw new IllegalArgumentException("Input variable signature mismatch");
                        }
                        
                        //cropping variable name and  $ out of main string and adding the new variable data
                        functionalScript = functionalScript.substring(0, i) + valueToInsert + functionalScript.substring(i+variableNameSize+1, functionalScript.length());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                throw new IllegalArgumentException("Variable failure");
            }
            
            
            // script compiler
            ScriptEngineManager manager = new ScriptEngineManager();
            ScriptEngine engine = manager.getEngineByName("javascript");
            
            System.out.println(engine);

            
            engine = manager.getEngineByName("js");
            
            System.out.println(engine);
            
            engine = manager.getEngineByName("JavaScript");
            
            System.out.println(engine);
            
            System.out.println("TO EXECUTE:");
            System.out.println(functionalScript);
            
            try {
//                List<String> rawInputData = new ArrayList<String>();
//
//                for (int i = 0; i < input.length(); i++) {
//                    if (input.charAt(i) != ' ') {
//                        rawInputData.add(String.valueOf(input.charAt(i)));
//                    }
//                }
                Object result = engine.eval(functionalScript);
                
                //boolean result imperative for while loop
                return (boolean) result;
                
            } catch (Exception e) {
                e.printStackTrace();
                throw new IllegalArgumentException("While loop input operation isn't of javascript syntax type");
            }
            
//            Stack<String> stackedElements = new Stack<String>();

//            for (String element : rawInputData) {
//                if (element.equals("(")) {
//                    stackedElements.add("("); 
//                } else if (element.equals(")")) {
//                    stackedElements.pop(); 
//                } else {
//                    
//                }
//            }
            
            
            
        }
	
	public void execute(Robot robot) {
            while (reverseMarkupWhile(this.rawOperation)) {
                System.out.println("LOOPING THROUGH WHILE LOOP");
                for (BaseBlock point : this.instructions) {
			point.execute(robot);
		}
            }
//            if (this.instructions != null) {
//		for (BaseBlock point : this.instructions) {
//			point.execute(robot);
//		}
//            }
	}
	
	public String stringFormat() {
            String rawCumulation = "";
            
            rawCumulation += "while (" + (this.rawOperation != null ? this.rawOperation.replace("$", "") : "") + ") {\n";
                
            if (this.instructions != null) {
                for (BaseBlock point : this.instructions) {
                        rawCumulation += point.stringFormat();
                }
            }
            
            rawCumulation += "}\n";

            return rawCumulation;
	}
}

