/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.guidesign.variables;


import com.mycompany.guidesign.NewJPanel;
import java.awt.Robot;
import java.util.*;
import com.mycompany.guidesign.helpers.*;
import java.awt.Dimension;
import java.awt.Point;
import java.io.Serializable;
import javax.swing.JLabel;

import com.mycompany.guidesign.blocks.BaseBlock;
import com.mycompany.guidesign.enums.VariableType;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Robot;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;

public class VariableDeclaration extends BaseBlock implements Serializable {
//	private List<BaseBlock> instructions;
//	
//        private JLabel hostLabel;
        private VariableType dataType;
        
        private Object data;
                
        private String name;
	
        private JLabel hostLabel;
        
        private String variableAssignmentErrors;
        
	public VariableDeclaration() {
		this.dataType = VariableType.UNKNOWN;
                this.data = "";
                this.name = "";
                this.variableAssignmentErrors = "";
	}
        
        public VariableDeclaration(VariableType dataType, String data) {
		this.dataType = dataType;
                this.data = data;
                this.name = "";
                this.variableAssignmentErrors = "";
	}
        
        public VariableDeclaration(VariableType dataType, int data) {
		this.dataType = dataType;
                this.data = data;
                this.name = "";
                this.variableAssignmentErrors = "";
	}
        
        public VariableDeclaration(VariableType dataType, boolean data) {
		this.dataType = dataType;
                this.data = data;
                this.name = "";
                this.variableAssignmentErrors = "";
	}

        
        public Object getData() {
            return this.data;
        }
        
        public void setData(Object type) {
            //setData current dataType test to ensure continuity
            
            System.out.println(this);
            System.out.println(this.dataType);
            
            try {
                switch (this.dataType) {
                    case VariableType.UNKNOWN:
                        this.data = type;
                    case VariableType.BOOLEAN:
                        this.data = Boolean.parseBoolean((String) type);
                    case VariableType.INTEGER:
                        this.data = Integer.parseInt((String) type);
                    case VariableType.STRING:
                        this.data = String.valueOf(type);
                }
            } catch (Exception e) {
                throw new IllegalArgumentException("setData() type is incorrect with input type");
            }
            
        }
        
        
        
        public VariableType getDataType() {
            return this.dataType;
        }
        
        public void setDataType(VariableType type) {
            
            this.dataType = type;
            
            System.out.println(this);
            System.out.println(this.dataType);
        }
        
        
        
        public void setJLabel(JLabel label) {
            this.hostLabel = label;
        }
        
        public JLabel getJLabel() {
            return this.hostLabel;
        }
        
       
        // variable declarations don't move
        public void moveRelativeToCurr(Dimension dimension) {
            Point point = this.hostLabel.getLocation();
            
            this.hostLabel.setBounds(point.x + dimension.width, point.y + dimension.height, this.hostLabel.getWidth(), this.hostLabel.getHeight());
        }
        
        public void updateDeletion(BaseBlock block) {}
        
        
        
        public void addVariableAssignmentErrors(String errorToAdd) {
            this.variableAssignmentErrors += errorToAdd + "\n";
        }
        
        public void clearVariableAssignmentErrors() {
            this.variableAssignmentErrors = "";
        }
        
        public String retreiveVariableAssignmentErrors() {
            return this.variableAssignmentErrors;
        }
        
        
        
        
        public String getName() {
            return this.name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        
        
        
	public void execute(Robot robot) {
            // nothing here (global variable declarations are already added via gui file to system lookup during simulation).
//            if (this.instructions != null) {
//		for (BaseBlock point : this.instructions) {
//			point.execute(robot);
//		}
//            }
//            NewJPanel.getDeclaredVariables(this);
	}
	
	public String stringFormat() {
//            String rawCumulation = "";
            
            switch (this.dataType) {
                case VariableType.UNKNOWN:
                    return "";
                case VariableType.STRING:
                    return "String " + this.name + " = " + this.data + ";\n";
                case VariableType.BOOLEAN:
                    return "boolean " + this.name + " = " + String.valueOf(this.data) + ";\n";
                case VariableType.INTEGER:
                    return "int " + this.name + " = " + String.valueOf(this.data) + ";\n";
            }
            
//            if (this.dataType == VariableType.UNKNOWN) {
//                return "";
//            } else if (this.dataType == ) {
//                
//            }
                
//            if (this.instructions != null) {
//                for (BaseBlock point : this.instructions) {
//                        rawCumulation += point.stringFormat();
//                }
//            }
             throw new IllegalArgumentException("Variable Error");
//            return rawCumulation;
	}
}

