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
public class Project implements Serializable {
    private List<JLabel> labelList;
    private List<BaseBlock> blockList;
    private List<String> nameList;
    
    public Project(List<JLabel> labelList, List<BaseBlock> blockList, List<String> nameList) {
        this.labelList = labelList;
        this.blockList = blockList;
        this.nameList = nameList;
    }
    
    public void setLabelList(List<JLabel> labelList) {
        this.labelList = labelList;
    }
    
    public void setBlockList(List<BaseBlock> blockList) {
        this.blockList = blockList;
    }
    
    public void setNameList(List<String> nameList) {
        this.nameList = nameList;
    }
    
    public List<JLabel> getLabelList() {
        return this.labelList;
    }
    
    public List<BaseBlock> getBlockList() {
        return this.blockList;
    }
    
    public List<String> getNameList() {
       return this.nameList;
    }
    
    
    
    
}
