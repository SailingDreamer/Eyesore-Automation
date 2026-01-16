package com.mycompany.guidesign.blocks;

import java.awt.Robot;

import com.mycompany.guidesign.enums.*;
import com.mycompany.guidesign.helpers.*;
import java.awt.Dimension;
import java.awt.Point;
import java.io.Serializable;
import javax.swing.JLabel;

public class BlockInfoPoint extends BaseBlock implements Serializable {
	
	private ClickType type;
	private Location location;
        
        private JLabel hostLabel;
        
        public BlockInfoPoint() {
            this.type = null;
            this.location = null;
        }
	
	public BlockInfoPoint(ClickType type, Location location) {
		this.type = type;
		this.location = location;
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

	public void setLocation(Location location) {
		this.location = location;
	}
        
        public Location getLocation() {
		return this.location;
	}

	public void setClickType(ClickType type) {
		this.type = type;
	}
        
        public ClickType getClickType() {
            return this.type;
        }

	public void execute(Robot robot) {
		robot.mouseMove(location.getX(), location.getY());
		if (null == this.type) {
                    throw new IllegalArgumentException("Please provide left or right click type");
                }
                switch (this.type) {
                    case LEFT_CLICK -> MouseKeyboardHelper.leftClick(robot);
                    case RIGHT_CLICK -> MouseKeyboardHelper.rightClick(robot);
                    default -> throw new IllegalArgumentException("Please provide left or right click type");
            }
	}

	public String stringFormat() {
            if (this.location == null || this.type == null) {
                return "";
            } else {
		return "robot.mouseMove(" 
		     + this.location.getX()
                     + ", "
		     + this.location.getY()
		     + ");\n"
		     + "robot.mousePress("
		     + ((type == ClickType.LEFT_CLICK) ? "InputEvent.Button1_MASK" : "InputEvent.BUTTON2_MASK")
		     + "); \n";
            }
	}
}

