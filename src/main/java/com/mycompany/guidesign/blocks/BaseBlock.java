package com.mycompany.guidesign.blocks;

import java.awt.Robot;

import com.mycompany.guidesign.helpers.StringRepresentation;
import java.awt.Dimension;
import java.io.Serializable;
import javax.swing.JLabel;

public abstract class BaseBlock implements StringRepresentation, Serializable{
    
    public abstract JLabel getJLabel();
    
    public abstract void setJLabel(JLabel label);
    
    public abstract void updateDeletion(BaseBlock block);
    
    public abstract void moveRelativeToCurr(Dimension dimension);
    
    public abstract String stringFormat();

    public abstract void execute(Robot robot);
}
