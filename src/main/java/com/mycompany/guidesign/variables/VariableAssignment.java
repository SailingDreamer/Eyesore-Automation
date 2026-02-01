/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guidesign.variables;

import com.mycompany.guidesign.NewJPanel;
import com.mycompany.guidesign.blocks.BaseBlock;
import com.mycompany.guidesign.enums.VariableType;
import java.awt.Robot;
import java.util.*;
import com.mycompany.guidesign.helpers.*;
import java.awt.Dimension;
import java.awt.Point;
import java.io.Serializable;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.swing.JLabel;

public class VariableAssignment extends BaseBlock implements Serializable {
//	private List<BaseBlock> instructions;
//	
//        private JLabel hostLabel;
    
//        private VariableType dataType;
        
        private VariableDeclaration assignedDeclaration;
        
        private Object assignmentData;
//        private String name;
	
        private JLabel hostLabel;
        
        private String errors;
        
	public VariableAssignment() {
//		this.instructions = new ArrayList<BaseBlock>();
                this.assignedDeclaration = null;
                this.errors = "";
	}
        
        public VariableAssignment(VariableDeclaration assignedDeclaration) {
		this.assignedDeclaration = assignedDeclaration;
                this.errors = "";
	}
        
        public void moveRelativeToCurr(Dimension dimension) {
             Point point = this.hostLabel.getLocation();
            
            this.hostLabel.setBounds(point.x + dimension.width, point.y + dimension.height, this.hostLabel.getWidth(), this.hostLabel.getHeight());
        }
        
        public void updateDeletion(BaseBlock block) {}
        
        public void setAssignmentData(Object dataToAssign) {
            this.assignmentData = dataToAssign;
        }
        
        public Object getAssignmentData() {
            return this.assignmentData;
        }
        
        
        
        public void setAssignedDeclaration(VariableDeclaration declaration) {
            this.assignedDeclaration = declaration;
        }
        
        public VariableDeclaration getAssignedDeclaration() {
            return this.assignedDeclaration;
        }
        
        
        public void setJLabel(JLabel label) {
            this.hostLabel = label;
        }
        
        public JLabel getJLabel() {
            return this.hostLabel;
        }
        
        public String getVariableError() {
            return this.errors;
        }
        
        public Object reverseMarkupVariable(String input) {
            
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
            
            System.out.println("TO ASSIGN:");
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
                return result;
                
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
//            if (this.instructions != null) {
//		for (BaseBlock point : this.instructions) {
//			point.execute(robot);
//		}
//            }

//            switch (assignedDeclaration.getDataType()) {




//            if (assignedDeclaration != null) {
//                if (this.assignedDeclaration.getDataType() == VariableType.UNKNOWN) {
//                    this.assignedDeclaration.addVariableAssignmentErrors("Please set type of variable in declaration");
//                    throw new IllegalStateException("Unknown data type of declaration");
//                }
//
//                try {
//                    System.out.println(this.assignedDeclaration.getName());
//                    System.out.println(this.assignedDeclaration.getDataType());
//                    System.out.println(this.assignmentData);
//                    System.out.println("---------------------------------");
//                    this.assignedDeclaration.setData(this.assignmentData);
//                } catch (Exception e) {
//                    this.assignedDeclaration.addVariableAssignmentErrors("Casting exception; ensure declared variable and assignment are of same type.");
//                    e.printStackTrace();
//                    throw new IllegalStateException("Cast Exception");
//                }
//            }
            
            
//            reverseMarkupVariable
                    
            if (assignedDeclaration != null) {
                if (this.assignedDeclaration.getDataType() == VariableType.UNKNOWN) {
                    this.assignedDeclaration.addVariableAssignmentErrors("Please set type of variable in declaration");
                    throw new IllegalStateException("Unknown data type of declaration");
                }

                try {
                    System.out.println(this.assignedDeclaration.getName());
                    System.out.println(this.assignedDeclaration.getDataType());
                    System.out.println(this.assignmentData);
                    System.out.println("---------------------------------");
                    
                    System.out.println("ENTERING VARIABLE INTERPRETATION");
                    
                    Object unidentifiedOutput = reverseMarkupVariable(String.valueOf(this.assignmentData));
                    
//                    switch(this.assignedDeclaration.getDataType()) {
//                        case VariableType.UNKNOWN:
//                            
//                    }

                    System.out.println("OUTPUT");
                    System.out.println(String.valueOf(unidentifiedOutput));
                            
                            
                    this.assignedDeclaration.setData(unidentifiedOutput);
                } catch (Exception e) {
                    this.assignedDeclaration.addVariableAssignmentErrors("Casting exception; ensure declared variable and assignment are of same type.");
                    e.printStackTrace();
                    throw new IllegalStateException("Cast Exception");
                }
            }
	}
	
	public String stringFormat() {
            if (this.assignedDeclaration != null) {
//                switch (this.assignedDeclaration.getDataType()) {
//                    case VariableType.UNKNOWN:
//                        this.assignedDeclaration.addVariableAssignmentErrors("Please set type of variable in declaration");
//                        return "";
//                    case VariableType.BOOLEAN:
//                        return this.assignedDeclaration.getName() + " = " + this.assignmentData + ";";
//                }
               
                if (this.assignedDeclaration.getDataType() == VariableType.UNKNOWN) {
                    this.assignedDeclaration.addVariableAssignmentErrors("Please set type of variable in declaration");
                    return "";
                }
                 
                return this.assignedDeclaration.getName() + " = " + this.assignmentData + "; \n";
                
            }
            return "";
	}
}

