package com.mycompany.guidesign.Extraneous;

import com.mycompany.guidesign.blocks.*;
import java.awt.Robot;

import com.mycompany.guidesign.enums.*;
import com.mycompany.guidesign.helpers.*;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Toolkit;
import java.io.Serializable;
import javax.swing.JLabel;

public class WindowBounceVirus extends BaseBlock implements Serializable {
	
        private JLabel hostLabel;
        
        public WindowBounceVirus() {
            this.hostLabel = null;
        }
	
        public void moveRelativeToCurr(Dimension dimension) {
            Point point = this.hostLabel.getLocation();
            
            this.hostLabel.setBounds(point.x + dimension.width, point.y + dimension.height, this.hostLabel.getWidth(), this.hostLabel.getHeight());
        }
        
        public void updateDeletion(BaseBlock block) {}
        
        public void setJLabel(JLabel label) {
            this.hostLabel = label;
        }
        
        public JLabel getJLabel() {
            return this.hostLabel;
        }

//	public void setLocation(Location location) {
//		this.location = location;
//	}
//        
//        public Location getLocation() {
//		return this.location;
//	}
//
//	public void setClickType(ClickType type) {
//		this.type = type;
//	}
//        
//        public ClickType getClickType() {
//            return this.type;
//        }

	public void execute(Robot robot) {
            
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

            YouAreAnIdiotVirus virus = new YouAreAnIdiotVirus(screenSize.width, screenSize.height, 20);

            Thread virusThread = new Thread(virus);

            virusThread.run();
	}

	public String stringFormat() {
            return  "Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();\n" +
                    "\n" +
                    "YouAreAnIdiotVirus virus = new YouAreAnIdiotVirus(screenSize.width, screenSize.height, 50);\n" +
                    "\n" +
                    "Thread virusThread = new Thread(virus);\n";
	}
}

