/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.guidesign;

import com.mycompany.guidesign.Listeners.KeyboardHook;
import com.mycompany.guidesign.Listeners.MouseHook;
import java.util.*;
import javax.swing.*;
import com.mycompany.guidesign.blocks.*;
import com.mycompany.guidesign.enums.*;
import com.mycompany.guidesign.helpers.*;
import java.awt.Point;
import java.awt.Robot;
import java.awt.AWTException;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import javax.swing.border.Border;

/**
 *
 * @author nathan
 */
public class NewJPanel extends javax.swing.JPanel {

    /**
     * Creates new form NewJPanel
     */
    // automation
    private Robot robot;
    
    // info for handling interactive GUI JPanel
    
    private int prevX;
    private int prevY;
    private boolean newClick;
    private JLabel currentMouseLabel;
    
    //thread info
    
    private RecordInputThread thread;
    
    private boolean isSimulationThreadRunning; 
    private boolean isAttributeButtonSelectionThreadRunning;
    // error
    
    String errorMessage;
    String adviceMessage;
    
    int indexOfCurrentLabel;
//    JLabel currentProgramLabel;
    
    int labelWidth;
    int labelHeight;
    
    List<BaseBlock> currentBlocks;
    List<String> currentBlocksNames;
    List<JLabel> currentBlockLabels;
    DefaultListModel<String> listModelInstruction;
    DefaultListModel<String> listModelOperation;
    
    //to be removed later - static thread jnativelistener instance because unregistering doesn't work yet
    
    public static MouseHook mouseHook;
    public static KeyboardHook keyboardHook;

    public NewJPanel() {
        initComponents();
        // custom changes
        
        //main panel layout is null
        
//        this.mainBlockPanel.setLayout(null);
        
//        this.labelWidth = 100+50;
//        this.labelHeight = 56+75;
        this.labelWidth = 100+25;
        this.labelHeight = 56+60;
        
        
        // custom changes end
      
        
        //thread
        
        this.isSimulationThreadRunning = false;
        this.isAttributeButtonSelectionThreadRunning = false;
        
        //thread end
        this.prevX = 0; 
        this.prevY = 0;
        this.newClick = true;
        
        try {
            this.robot = new Robot();
        } catch (AWTException e) {
            e.printStackTrace();
        }
                
        this.indexOfCurrentLabel = 0;
        this.currentBlocks = new ArrayList<BaseBlock>();
        this.currentBlocksNames = new ArrayList<String>();
        this.currentBlockLabels = new ArrayList<JLabel>();
//        initializeMainStartingBlock();
        initializeLists();
        update();
    }

    public void initializeMainStartingBlock() {
        currentBlocks.add(new BlockOperation());
    }

    public void initializeLists() {
        this.listModelInstruction = new DefaultListModel<>();
        this.listModelOperation = new DefaultListModel<>();

        this.listModelInstruction.addElement("Basic Operation");
        this.listModelInstruction.addElement("Block Wait");
        this.listModelInstruction.addElement("Block Point");
        this.listModelInstruction.addElement("Block Type");

        this.listModelOperation.addElement("If Statement");
    }

    public void update() {
        validInstructionList.setModel(this.listModelInstruction);
        validOperationList.setModel(this.listModelOperation);

    }

    
    public void render() {
        if (this.errorMessage != null) {
            outputErrorLabel.setText("Error: " + this.errorMessage);
        }
        
        if (this.adviceMessage != null) {
            adviceOutputLabel.setText("Advice: " + this.adviceMessage);
        }
        
        if (!this.currentBlockLabels.isEmpty()) {
            if (this.indexOfCurrentLabel == -1) {
                outputTextClickAndTypeInterruptInfoTextPlane.setText("");
                currentElementOutput.setText("");
            } else {
                BaseBlock block = this.currentBlocks.get(this.indexOfCurrentLabel);

                outputTextClickAndTypeInterruptInfoTextPlane.setText(block.stringFormat());
                currentElementOutput.setText(this.currentBlocksNames.get(this.indexOfCurrentLabel));
                
                currentElementTypeOutput.setText(block.getClass().getSimpleName());
            }
        }
        
        Border borderBlack = BorderFactory.createLineBorder(Color.BLACK, 1);
        
        //set everything to black
        for (int i = 0; i < this.currentBlockLabels.size(); i++) {
//            if (this.currentBlocks.get(i).getClass() == )
            this.currentBlockLabels.get(i).setBorder(borderBlack);
        }
        
        //set the current selected label to yellow
        if (this.indexOfCurrentLabel != -1 && !currentBlockLabels.isEmpty()) {
            Border border = BorderFactory.createLineBorder(Color.YELLOW, 1);
            this.currentBlockLabels.get(this.indexOfCurrentLabel).setBorder(border);
        }
        
//        for (int )
        
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        menuBar1 = new java.awt.MenuBar();
        menu1 = new java.awt.Menu();
        menu2 = new java.awt.Menu();
        menuBar2 = new java.awt.MenuBar();
        menu3 = new java.awt.Menu();
        menu4 = new java.awt.Menu();
        mainBlockPanel = new javax.swing.JPanel();
        addOperatorButton = new javax.swing.JButton();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 1000), new java.awt.Dimension(0, 1000), new java.awt.Dimension(32767, 1000));
        addInstructionButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        validInstructionList = new javax.swing.JList<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        validOperationList = new javax.swing.JList<>();
        startRecordingButton = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        currentElementOutput = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        endRecordingButton = new javax.swing.JButton();
        outputErrorLabel = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        outputTextClickAndTypeInterruptInfoTextPlane = new javax.swing.JTextPane();
        operationOrInstructionNameField = new javax.swing.JTextField();
        removeBlock = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        adviceOutputLabel = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        currentElementTypeOutput = new javax.swing.JLabel();
        findProjectButton = new javax.swing.JButton();
        saveProjectButton = new javax.swing.JButton();
        saveProjectNameTextField = new javax.swing.JTextField();
        stopSimulationButton = new javax.swing.JButton();
        simulateCurrentPathwayButton = new javax.swing.JButton();

        menu1.setLabel("File");
        menuBar1.add(menu1);

        menu2.setLabel("Edit");
        menuBar1.add(menu2);

        menu3.setLabel("File");
        menuBar2.add(menu3);

        menu4.setLabel("Edit");
        menuBar2.add(menu4);

        mainBlockPanel.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        mainBlockPanel.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                mainBlockPanelMouseDragged(evt);
            }
        });
        mainBlockPanel.addMouseWheelListener(this::mainBlockPanelMouseWheelMoved);
        mainBlockPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                mainBlockPanelMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                mainBlockPanelMouseReleased(evt);
            }
        });

        javax.swing.GroupLayout mainBlockPanelLayout = new javax.swing.GroupLayout(mainBlockPanel);
        mainBlockPanel.setLayout(mainBlockPanelLayout);
        mainBlockPanelLayout.setHorizontalGroup(
            mainBlockPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 636, Short.MAX_VALUE)
        );
        mainBlockPanelLayout.setVerticalGroup(
            mainBlockPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 552, Short.MAX_VALUE)
        );

        addOperatorButton.setText("Add Operator");
        addOperatorButton.addActionListener(this::addOperatorButtonActionPerformed);

        addInstructionButton.setText("Add Instruction");
        addInstructionButton.addActionListener(this::addInstructionButtonActionPerformed);

        validInstructionList.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(validInstructionList);

        validOperationList.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(validOperationList);

        startRecordingButton.setText("Record Events");
        startRecordingButton.addActionListener(this::startRecordingButtonActionPerformed);

        jLabel1.setText("Selected Element:");

        currentElementOutput.setText("\"\"");

        jLabel3.setText("Eyesore Automation™ Automator/Emulator MK1");

        endRecordingButton.setText("Stop Recording");
        endRecordingButton.addActionListener(this::endRecordingButtonActionPerformed);

        outputErrorLabel.setText("Error:");
        outputErrorLabel.addHierarchyBoundsListener(new java.awt.event.HierarchyBoundsListener() {
            public void ancestorMoved(java.awt.event.HierarchyEvent evt) {
                outputErrorLabelAncestorMoved(evt);
            }
            public void ancestorResized(java.awt.event.HierarchyEvent evt) {
            }
        });

        jScrollPane3.setViewportView(outputTextClickAndTypeInterruptInfoTextPlane);

        operationOrInstructionNameField.setText("name");

        removeBlock.setText("removeSelectedBlock");
        removeBlock.addActionListener(this::removeBlockActionPerformed);

        adviceOutputLabel.setText("Advice:");

        jLabel2.setText("Selected Element Type:");

        currentElementTypeOutput.setText("\"\"");

        findProjectButton.setText("Find Project");
        findProjectButton.addActionListener(this::findProjectButtonActionPerformed);

        saveProjectButton.setText("Save Project");
        saveProjectButton.addActionListener(this::saveProjectButtonActionPerformed);

        saveProjectNameTextField.setText("project name");

        stopSimulationButton.setText("Stop Simulation");
        stopSimulationButton.addActionListener(this::stopSimulationButtonActionPerformed);

        simulateCurrentPathwayButton.setText("Simulate Selected Block");
        simulateCurrentPathwayButton.addActionListener(this::simulateCurrentPathwayButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(outputErrorLabel)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(adviceOutputLabel))
                            .addComponent(mainBlockPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(startRecordingButton)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(endRecordingButton))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(currentElementOutput))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(addOperatorButton))
                                .addGap(24, 24, 24)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(addInstructionButton)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(removeBlock)
                                    .addComponent(operationOrInstructionNameField, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(currentElementTypeOutput))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(simulateCurrentPathwayButton)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(stopSimulationButton))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel3))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(findProjectButton)
                        .addGap(108, 108, 108)
                        .addComponent(saveProjectButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(saveProjectNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(76, 76, 76)
                .addComponent(filler1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(138, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(findProjectButton)
                            .addComponent(saveProjectButton)
                            .addComponent(saveProjectNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(addOperatorButton)
                                    .addComponent(addInstructionButton)
                                    .addComponent(operationOrInstructionNameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(14, 14, 14)
                                        .addComponent(removeBlock)))
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 52, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel1)
                                    .addComponent(currentElementOutput))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel2)
                                    .addComponent(currentElementTypeOutput))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(startRecordingButton)
                                    .addComponent(endRecordingButton))
                                .addGap(38, 38, 38)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(stopSimulationButton)
                                    .addComponent(simulateCurrentPathwayButton))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 137, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(mainBlockPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(outputErrorLabel)
                            .addComponent(adviceOutputLabel))
                        .addContainerGap())
                    .addComponent(filler1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents
    
    private void resizeFont(JButton button, int magnitudeSmaller) {
         // 1. Get the existing font
        Font currentFont = button.getFont();
        
        // 2. Create a new, smaller font (e.g., reduce size by 4 points)
        Font newFont = new Font(currentFont.getName(), currentFont.getStyle(), currentFont.getSize() - magnitudeSmaller);
        
        // 3. Apply the new font
        button.setFont(newFont);
    }
    
    //methods for the embedded thread. Alligns (other) to (current)
    public void allignToCurrentMouse(JLabel current, JLabel other, Dimension offset) {
//        other.setBounds(current.getX() + offset.width, current.getY() + offset.height, other.getWidth(), other.getHeight());
        Point currentPoint = current.getLocation();
        Point otherPoint = other.getLocation();
        
        getCurrentBlock().moveRelativeToCurr(new Dimension((currentPoint.x-otherPoint.x) + (int) offset.getWidth(),(currentPoint.y-otherPoint.y)+(int) offset.getHeight()));
    }
    
        
    public void setAttributeSelectionThreadIsRunningToFalse() {
        this.isAttributeButtonSelectionThreadRunning = false;
    }
    
    
    public BaseBlock getCurrentBlock() {
        return this.currentBlocks.get(this.indexOfCurrentLabel);
    }
    
    public JLabel getCurrentBlockLabel() {
        return this.currentMouseLabel;
    }
    
    //clear all members (combined with render()
    public void clearAllCurrentDataAndRender() {
        this.currentMouseLabel = null;
        this.indexOfCurrentLabel = -1;
        this.errorMessage = "";
        this.adviceMessage = "";
        render();
    }
    
    public int getCurrentBlockIndex() {
        return this.indexOfCurrentLabel;
    }
    
    public void setAdvice(String advice) {
        this.adviceMessage = advice;
    }
    
    private class MemberSelectionIfBlock implements Runnable {
        
        private boolean isTheIfTrueSide;
        
        public MemberSelectionIfBlock(boolean isTheIfTrueSide) {
            this.isTheIfTrueSide = isTheIfTrueSide;
        }
        
        @Override
        public void run() {
//            BlockIf currentSelectedBlockIf = (BlockIf) getCurrentBlock();
//            JLabel currentSelectedLabel = getCurrentBlockLabel();
            BlockIf currentSelectedBlockIf = (BlockIf) getCurrentBlock();
            JLabel currentSelectedLabel = getCurrentBlockLabel();
//            BlockIf currentSelectedBlockIf = (BlockIf) currentBlocks.get(this.currentBlockIndex);
//            JLabel currentSelectedLabel = (JLabel) currentBlockLabels.get(this.currentBlockIndex);
            
//            if (currentSelectedBlock instanceof BlockIf) {
                //initially removing the set variables
                clearAllCurrentDataAndRender();

                //waiting for new 'other' selection
                while (getCurrentBlockIndex() == -1) {
                    try {
                        Thread.sleep(10);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                
                //logic ordering update
                if (this.isTheIfTrueSide) {
                    currentSelectedBlockIf.setIfTrue(getCurrentBlock());
                } else {
                    currentSelectedBlockIf.setIfFalse(getCurrentBlock());
                }
                
                //graphical update
                if (this.isTheIfTrueSide) {
                    //moves to right (true)
                    
                    //width, height for constructor
                    allignToCurrentMouse(currentSelectedLabel, getCurrentBlockLabel(), new Dimension(-80, 120));
                } else {
                    allignToCurrentMouse(currentSelectedLabel, getCurrentBlockLabel(), new Dimension(80, 120));
                }
//            } 
//            else {
//                setAdvice("Please select ");
//            }
            System.out.println("ending");
            render();
            
            setAttributeSelectionThreadIsRunningToFalse();

        }
    }
    
    private void addOperatorButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addOperatorButtonActionPerformed
        String selectedValue = validOperationList.getSelectedValue();
        
        if (selectedValue == null) {
            this.errorMessage = "No type selected";
            render();
        } else {
            
//            try {
//                FileOutputStream stream = new FileOutputStream("Resources/Images/myfilebruh.txt", true);
//                PrintWriter pw = new PrintWriter(stream);
//                
//                pw.println("shut the fuck up");
//                pw.close();
//                System.out.println("written");
//            } catch (Exception e) {
//                e.printStackTrace();
//            }

            this.currentBlocksNames.add(operationOrInstructionNameField.getText());
            
//            ImageIcon icon = new ImageIcon("/com/mycompany/Images/OperatorImage.png");
            //jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/mycompany/Images/InstructionImage.png"))); 
//            ImageIcon icon = new ImageIcon(getClass().getResource("src/main/java/com/mycompany/Images/OperationImage.png"));
            ImageIcon icon = new ImageIcon("Resources/Images/OperationImage.png");
            JLabel addedLabel = new JLabel(operationOrInstructionNameField.getText(), icon, SwingConstants.CENTER);
            
//            Border border = BorderFactory.createLineBorder(Color.GRAY, 1);
//            addedLabel.setBorder(border);
            
            // icon above text
//            addedLabel.setText(operationOrInstructionNameField.getText());
            addedLabel.setVerticalTextPosition(SwingConstants.BOTTOM);
            addedLabel.setHorizontalTextPosition(SwingConstants.CENTER);
//            addedLabel.setIconTextGap(50); 

            //adding extra buttons according to type
            
            switch (selectedValue) {
                case "If Statement":
                    //internal block representation
                    this.currentBlocks.add(new BlockIf());
                    
                    //two buttons representing the false and true values for if statement output
                    addedLabel.setLayout(new BorderLayout());
                    
                    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
                    
                    JButton changeTrueChannel = new JButton("True");
                    JButton changeFalseChannel = new JButton("False");
                    
                    //resize the font
                    resizeFont(changeTrueChannel,  4);
                    resizeFont(changeFalseChannel, 4);
                    
                    //increase the internal textblock button margins
                    changeTrueChannel.setMargin(new Insets(3, 3, 3, 3));
                    changeFalseChannel.setMargin(new Insets(3, 3, 3, 3));
                    
                    changeTrueChannel.setPreferredSize(new Dimension(50, 20));
                    changeFalseChannel.setPreferredSize(new Dimension(50, 20));

                    buttonPanel.setOpaque(false);
                    
                    // Set the button click operations
                    
                    changeTrueChannel.addActionListener(e -> {
                        if (this.isAttributeButtonSelectionThreadRunning) {
                            setAdvice("Do not select another connection button after the first");
                            render();
                            return;
                        }
                        
                        System.out.println("buttonclicked1");
                        
                        //update early to ensure the current blocks are updated 
//                        System.out.println(((JButton) e.getSource()).getParent());
                        this.currentMouseLabel = (JLabel) ((JPanel) ((JButton) e.getSource()).getParent()).getParent();
                        this.indexOfCurrentLabel = this.currentBlockLabels.indexOf(this.currentMouseLabel);
                        
                        this.adviceMessage = "Please select a block to be activated if the IfBlock condition is true";
                        
                        
                        MemberSelectionIfBlock operationTrue = new MemberSelectionIfBlock(true);
                        Thread threadTrue = new Thread(operationTrue);
                        threadTrue.start();
                        
                        this.isAttributeButtonSelectionThreadRunning = true;
                    });
                    
                    changeFalseChannel.addActionListener(e -> {
                        if (this.isAttributeButtonSelectionThreadRunning) {
                            setAdvice("Do not select another connection button after the first");
                            render();
                            return;
                        }
                        
                        System.out.println("buttonclicked2");
                        
                        this.currentMouseLabel = (JLabel) ((JPanel) ((JButton) e.getSource()).getParent()).getParent();
                        this.indexOfCurrentLabel = this.currentBlockLabels.indexOf(this.currentMouseLabel);
                        
                        this.adviceMessage = "Please select a block to be activated if the IfBlock condition is true";
                        
                        MemberSelectionIfBlock operationFalse = new MemberSelectionIfBlock(false);
                        Thread threadFalse = new Thread(operationFalse);
                        threadFalse.start();
                        
                        this.isAttributeButtonSelectionThreadRunning = true;
                    });
                    
                    //final configuration parent/child additions
                    buttonPanel.add(changeTrueChannel);
                    buttonPanel.add(changeFalseChannel);
                    
                    addedLabel.add(buttonPanel, BorderLayout.SOUTH);
                    
                    render();
                    break;
//                default:
//                    this.errorMessage = "No type selected";
//                    render();
//                    return;
            }
            
            //put the label on our linked logic blocks
            this.currentBlocks.getLast().setJLabel(addedLabel);
            
            //add the labels to the labels list
            this.currentBlockLabels.add(addedLabel);

            //add the new label to the main panel
            this.mainBlockPanel.add(addedLabel);

            // (100, 58) width and height of image); (0, 0) is the origin.
            addedLabel.setBounds(0, 0, this.labelWidth, this.labelHeight);
            
            //switch current displayed element to current
            this.indexOfCurrentLabel = this.currentBlocks.size()-1;
            render();
        }
    }//GEN-LAST:event_addOperatorButtonActionPerformed
    
    private class MemberSelectionWaitBlock implements Runnable {
        
//        private boolean isTheIfTrueSide;
//        
//        public MemberSelectionIfBlock(boolean isTheIfTrueSide) {
//            this.isTheIfTrueSide = isTheIfTrueSide;
//        }
        
        @Override
        public void run() {
//            BlockIf currentSelectedBlockIf = (BlockIf) getCurrentBlock();
//            JLabel currentSelectedLabel = getCurrentBlockLabel();
            BlockWait currentSelectedBlockWait = (BlockWait) getCurrentBlock();
            JLabel currentSelectedLabel = getCurrentBlockLabel();
//            BlockIf currentSelectedBlockIf = (BlockIf) currentBlocks.get(this.currentBlockIndex);
//            JLabel currentSelectedLabel = (JLabel) currentBlockLabels.get(this.currentBlockIndex);
            
//            if (currentSelectedBlock instanceof BlockIf) {
                //initially removing the set variables
                clearAllCurrentDataAndRender();

                //waiting for new 'other' selection
                while (getCurrentBlockIndex() == -1) {
                    try {
                        Thread.sleep(10);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                
                //logic ordering update
                currentSelectedBlockWait.setFollowingBlock(getCurrentBlock());
                
                //graphical update
                allignToCurrentMouse(currentSelectedLabel, getCurrentBlockLabel(), new Dimension(0, 120));
//            } 
//            else {
//                setAdvice("Please select ");
//            }
            System.out.println("ending");
            render();
            
            setAttributeSelectionThreadIsRunningToFalse();

        }
    }
    
    private class MemberSelectionOperatorBlock implements Runnable {
        
//        private boolean isTheIfTrueSide;
//        
//        public MemberSelectionIfBlock(boolean isTheIfTrueSide) {
//            this.isTheIfTrueSide = isTheIfTrueSide;
//        }
        
        @Override
        public void run() {
//            BlockIf currentSelectedBlockIf = (BlockIf) getCurrentBlock();
//            JLabel currentSelectedLabel = getCurrentBlockLabel();
            BlockOperation currentSelectedBlockOperation = (BlockOperation) getCurrentBlock();
            JLabel currentSelectedLabel = getCurrentBlockLabel();
//            BlockIf currentSelectedBlockIf = (BlockIf) currentBlocks.get(this.currentBlockIndex);
//            JLabel currentSelectedLabel = (JLabel) currentBlockLabels.get(this.currentBlockIndex);
            
//            if (currentSelectedBlock instanceof BlockIf) {
                //initially removing the set variables
                clearAllCurrentDataAndRender();

                //waiting for new 'other' selection
                while (getCurrentBlockIndex() == -1) {
                    try {
                        Thread.sleep(10);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                
                BaseBlock followingSelectedBlock = getCurrentBlock();
//                JLabel followingBlockLabel = getCurrentBlockLabel();
                
                
                //logic ordering update in the operation's list based on the proximity to neighboring jlabels
                //this also updates the width spacing and all other measures
                currentSelectedBlockOperation.addOtherBlock(followingSelectedBlock);
                
                //graphical update
                
//                List<BaseBlock> blocksInOperation = currentSelectedBlockOperation.getStorageArray();
                
                //total width
                
                        
            System.out.println("ending");
            render();
            
            setAttributeSelectionThreadIsRunningToFalse();

        }
    }
    
//    public void relocateOperationOffshoots() {
//        
//    }
//    
//    public int getPositionToPlaceInBetweenOperationOffshoots() {
//        
//    }
    
    private void addInstructionButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addInstructionButtonActionPerformed
        String selectedValue = validInstructionList.getSelectedValue();
        
        if (selectedValue == null) {
            this.errorMessage = "No type selected";
            render();
        } else {


            this.currentBlocksNames.add(operationOrInstructionNameField.getText());
            
            ImageIcon icon = new ImageIcon("Resources/Images/InstructionImage.png");
            JLabel addedLabel = new JLabel(operationOrInstructionNameField.getText(), icon, SwingConstants.CENTER);
            
            //add a border
            Border border = BorderFactory.createLineBorder(Color.BLACK, 1);
            addedLabel.setBorder(border);
            
            addedLabel.setVerticalTextPosition(SwingConstants.BOTTOM);
            addedLabel.setHorizontalTextPosition(SwingConstants.CENTER);
            
            addedLabel.setLayout(new BorderLayout());
//                    
//            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
            
            
            switch (selectedValue) {
                case "Basic Operation":
                    JButton button = new JButton("connect");
                    
                    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
                    
//                    JButton changeTrueChannel = new JButton("True");
//                    JButton changeFalseChannel = new JButton("False");
//                    
                    //resize the font
                    
                    button.addActionListener(e -> {
                        if (this.isAttributeButtonSelectionThreadRunning) {
                            setAdvice("Do not select another connection button after the first");
                            render();
                            return;
                        }
                        
                        this.currentMouseLabel = (JLabel) ((JPanel) ((JButton) e.getSource()).getParent()).getParent();
                        this.indexOfCurrentLabel = this.currentBlockLabels.indexOf(this.currentMouseLabel);
                        
                        this.adviceMessage = "Please select a block to follow after this wait";
                        
                        
                        MemberSelectionOperatorBlock operation = new MemberSelectionOperatorBlock();
                        Thread thread = new Thread(operation);
                        thread.start();
                        
                        this.isAttributeButtonSelectionThreadRunning = true;
                    });
                    
//                    button.setVerticalTextPosition(SwingConstants.BOTTOM);
                    
                    resizeFont(button,  4);
                    
                    //increase the internal textblock button margins
//                    changeTrueChannel.setMargin(new Insets(3, 3, 3, 3));
                    button.setMargin(new Insets(3, 3, 3, 3));
                    
//                    changeTrueChannel.setPreferredSize(new Dimension(50, 20));
                    button.setPreferredSize(new Dimension(50, 20));

                    buttonPanel.setOpaque(false);
                    
                    buttonPanel.add(button);
                    
                    addedLabel.add(buttonPanel, BorderLayout.SOUTH);
                    
                    this.currentBlocks.add(new BlockOperation());
                    
                    render();
                    
                    break;
                case "Block Point":
                    this.currentBlocks.add(new BlockInfoPoint());
                    break;
                case "Block Type":
                    this.currentBlocks.add(new BlockTypePoint());
                    break;
                case "Block Wait":
                        
                    JTextField field = new JTextField("delay");
                    JButton buttonWait = new JButton("connect");
                    
                    JPanel buttonPanelWait = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
                    
//                    JButton changeTrueChannel = new JButton("True");
//                    JButton changeFalseChannel = new JButton("False");
//                    
                    //resize the font
                    
                    field.addActionListener(e -> {
                        
//                        if (field.getText())
                        this.currentMouseLabel = (JLabel) ((JPanel) ((JTextField) e.getSource()).getParent()).getParent();
                        this.indexOfCurrentLabel = this.currentBlockLabels.indexOf(this.currentMouseLabel);
                        
                        //get the current block and update its time with the provided text input in the text field
//                        System.out.println("detected output: " + ((JTextField) e.getSource()).getText());
                        ((BlockWait) getCurrentBlock()).setDelay(Integer.parseInt(((JTextField) e.getSource()).getText()));
                    });
                    
                    buttonWait.addActionListener(e -> {
                        if (this.isAttributeButtonSelectionThreadRunning) {
                            setAdvice("Do not select another connection button after the first");
                            render();
                            return;
                        }
                        
                        this.currentMouseLabel = (JLabel) ((JPanel) ((JButton) e.getSource()).getParent()).getParent();
                        this.indexOfCurrentLabel = this.currentBlockLabels.indexOf(this.currentMouseLabel);
                        
                        this.adviceMessage = "Please select a block to follow after this wait";
                        
                        
                        MemberSelectionWaitBlock operation = new MemberSelectionWaitBlock();
                        Thread thread = new Thread(operation);
                        thread.start();
                        
                        this.isAttributeButtonSelectionThreadRunning = true;
                    });
                    
//                    button.setVerticalTextPosition(SwingConstants.BOTTOM);
                    
                    resizeFont(buttonWait,  4);
                    
                    //increase the internal textblock button margins
//                    changeTrueChannel.setMargin(new Insets(3, 3, 3, 3));
                    buttonWait.setMargin(new Insets(3, 3, 3, 3));
                    
//                    changeTrueChannel.setPreferredSize(new Dimension(50, 20));
                    buttonWait.setPreferredSize(new Dimension(50, 20));

                    buttonPanelWait.setOpaque(false);
                    
                    buttonPanelWait.add(field);
                    buttonPanelWait.add(buttonWait);
                    
                    
                    
                    addedLabel.add(buttonPanelWait, BorderLayout.SOUTH);
                    
                    this.currentBlocks.add(new BlockWait());
                    break;
//                default:
//                    this.errorMessage = "No type selected";
//                    render();
//                    return;
            }
            
            //put the label on our linked logic blocks
            this.currentBlocks.getLast().setJLabel(addedLabel);
            
            //add the labels to the labels list
            this.currentBlockLabels.add(addedLabel);
            
            //add the new label to the main panel
            this.mainBlockPanel.add(addedLabel);
            
            
            // (100, 58) width and height of image); (0, 0) is the origin.
            addedLabel.setBounds(0, 0, this.labelWidth, this.labelHeight);
            
            //switch current displayed element to current
            this.indexOfCurrentLabel = this.currentBlocks.size()-1;
            render();
        }
    }//GEN-LAST:event_addInstructionButtonActionPerformed

    private void startRecordingButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_startRecordingButtonActionPerformed
        // TODO add your handling code here:
        if (this.indexOfCurrentLabel != -1) {
            BaseBlock selectedBlock = this.currentBlocks.get(this.indexOfCurrentLabel);
            
            if (selectedBlock instanceof BlockIf) {
                this.adviceMessage = "Please click a point on the screen; the location and RGB value will be saved for the conditional.";
            } else if (selectedBlock instanceof BlockInfoPoint) {
                this.adviceMessage = "Click a point on the screen; your click along with the location will be recorded.";
            } else if (selectedBlock instanceof BlockOperation) {
                this.adviceMessage = "Please edit the attached infopoints and typepoints; no mouse or keyboard input will be recorded.";
                //we don't want active change for the Operations, so we return early
                return;
            } else if (selectedBlock instanceof BlockTypePoint) {
                this.adviceMessage = "Please type some information and hit the 'stop recording' when finished to save the characters.";
            } else if (selectedBlock instanceof BlockWait) {
                this.adviceMessage = "You are not to record wait blocks; please enter the delay time (in ms) into the block's textfield.";
                return;
            }
            
            render();
            
//            System.out.println(this.indexOfCurrentLabel);
//            System.out.println(this.currentBlocks.get(this.indexOfCurrentLabel));
//            System.out.println(this.currentBlocks.toString());
            this.thread = new RecordInputThread(selectedBlock, this.robot);
            this.thread.start();
        }
    }//GEN-LAST:event_startRecordingButtonActionPerformed

    private void endRecordingButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_endRecordingButtonActionPerformed
        // TODO add your handling code here:
        if (thread != null) {
            this.thread.end();
        }
        render();
    }//GEN-LAST:event_endRecordingButtonActionPerformed
    
    private void moveLabelRelative(JLabel label, Dimension dimension) {
        Point p = label.getLocation();
        label.setBounds((int) (p.getX() + dimension.getWidth()), (int) (p.getY() + dimension.getHeight()), label.getWidth(), label.getHeight());
    }
    
    private void moveAllLabelsRelative(Dimension dimension) {
        for (JLabel label : this.currentBlockLabels) {
            moveLabelRelative(label, dimension);
        }
    }
    
    private void updateMouseLabelPosition(int xRaw, int yRaw) {
        if (!this.newClick) {
            int xDelta = (xRaw - this.prevX);
            int yDelta = (yRaw - this.prevY);
            
            if (this.currentMouseLabel == null) {
                moveAllLabelsRelative(new Dimension(xDelta, yDelta));
                
//                this.prevX = xRaw;
//                this.prevY = yRaw;
            } else {
//                Point point = this.currentMouseLabel.getLocation();
//
//                int xCoor = point.x;
//                int yCoor = point.y;

//                int xDelta = (xRaw - this.prevX);
//                int yDelta = (yRaw - this.prevY);

    //            this.currentMouseLabel.setBounds(xCoor + xDelta, yCoor + yDelta, this.labelWidth, this.labelHeight);

                //get the logic block and move relative dimension
                this.currentBlocks.get(this.indexOfCurrentLabel).moveRelativeToCurr(new Dimension(xDelta, yDelta));

//                this.prevX = xRaw;
//                this.prevY = yRaw;
            }
            this.prevX = xRaw;
            this.prevY = yRaw;
        } else {
            int i = 0;
            for (JLabel label : this.currentBlockLabels) {
                Point point = label.getLocation();
                int xCoor = point.x;
                int yCoor = point.y;

                if (xRaw >= xCoor 
                    && xRaw <= xCoor + this.labelWidth
                    && yRaw >= yCoor
                    && yRaw <= yCoor + this.labelHeight) {
                        
//                        int xDelta = xRaw - this.prevX;
//                        int yDelta = yRaw - this.prevY;

//                        if (this.newClick) {
//                            this.prevX = xRaw;
//                            this.prevY = yRaw;
                            this.newClick = false;
                            this.indexOfCurrentLabel = i;
                            render();
//                        }
                        
//                        label.setBounds(xCoor + xDelta, yCoor + yDelta, this.labelWidth, this.labelHeight);
                        
//                        this.currentBlocks.get(i).moveRelativeToCurr(new Dimension(xDelta, yDelta));
                        
                        this.prevX = xRaw;
                        this.prevY = yRaw;
                        this.currentMouseLabel = label;
                        
                        //set the current selected label to front
                        this.mainBlockPanel.setComponentZOrder(label, 0);
                        
                        return;
                }
               
                i++;
            }
            // if no labels in the region of the mouse are found, move all labels to create the effect of interactive jpanel moving
            
            this.prevX = xRaw;
            this.prevY = yRaw;
            
            this.currentMouseLabel = null;
            this.newClick = false;
        }
        
        render();
    }
    private void mainBlockPanelMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mainBlockPanelMouseDragged
        // TODO add your handling code here:
        
//        System.out.println(evt.getX());
//        System.out.println(evt.getY());
//        System.out.println("Pressed down \n ---------------------------------");

        updateMouseLabelPosition(evt.getX(), evt.getY());

    }//GEN-LAST:event_mainBlockPanelMouseDragged

    private void outputErrorLabelAncestorMoved(java.awt.event.HierarchyEvent evt) {//GEN-FIRST:event_outputErrorLabelAncestorMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_outputErrorLabelAncestorMoved
    
    private void mainBlockPanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mainBlockPanelMouseClicked
        // TODO add your handling code here:
        
        this.prevX = evt.getX();
        this.prevY = evt.getY();
        this.currentMouseLabel = null;
//        this.indexOfCurrentLabel = -1;
//        this.newClick = true;
        updateMouseLabelPosition(evt.getX(), evt.getY());
        this.newClick = true;
    }//GEN-LAST:event_mainBlockPanelMouseClicked

    private void mainBlockPanelMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mainBlockPanelMouseReleased
        // TODO add your handling code here:
        this.newClick = true;
        
        this.currentMouseLabel = null;
//        this.indexOfCurrentLabel = -1;
        
    }//GEN-LAST:event_mainBlockPanelMouseReleased

    private void removeBlockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removeBlockActionPerformed
        // TODO add your handling code here:
        if (this.indexOfCurrentLabel != -1) {
            
            for (BaseBlock block : this.currentBlocks) {
                block.updateDeletion(getCurrentBlock());
            }
            
    //        this.currentElement = null;
//            if (currentMouseLabel != null) {
            this.mainBlockPanel.remove(this.currentBlockLabels.get(this.indexOfCurrentLabel));
//            this.mainBlockPanel.remove(this.currentMouseLabel);
//            }
            this.currentBlockLabels.remove(this.indexOfCurrentLabel);
            this.currentBlocks.remove(this.indexOfCurrentLabel);
            this.currentBlocksNames.remove(this.indexOfCurrentLabel);
            
            this.currentMouseLabel = null;
            this.mainBlockPanel.repaint();
    //        this.currentMouseLabel = null;
            this.indexOfCurrentLabel = -1;
        }
    }//GEN-LAST:event_removeBlockActionPerformed

    private void mainBlockPanelMouseWheelMoved(java.awt.event.MouseWheelEvent evt) {//GEN-FIRST:event_mainBlockPanelMouseWheelMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_mainBlockPanelMouseWheelMoved
    
    
    
    
    
    
    
    
    
    
    
    
    
    public void saveDataWithCurrentFileName() {
        saveData(saveProjectNameTextField.getText());
    }
    
    public void saveData(String fileNameRaw) {
        Project project = new Project(this.currentBlockLabels, this.currentBlocks, this.currentBlocksNames);
        String fileName = fileNameRaw + ".ser";
            
        try (FileOutputStream fileOut = new FileOutputStream(fileName);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            // Creates a FileWriter object to write to the file named "data.txt"
//            FileWriter fileWriter = new FileWriter("project1");
            
            // Writes the string data to the file
            out.writeObject(project);
            
            // Closes the writer, which ensures all data is flushed to the file
//            fileWriter.close(); 
            System.out.println("Data successfully saved to data.txt");
        } catch (IOException i) {
            
            this.errorMessage = "Data couldn't be saved. Please choose a new file name or use a correct path";
            render();
            
            i.printStackTrace();
            return;
        }
    }
    
    private void saveProjectButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveProjectButtonActionPerformed
        String projectName = saveProjectNameTextField.getText();
        
        saveData(projectName);
//        setAdvice("'" + projectName + "' saved successfully.");
//        saveProjectNameTextField.setText(projectName);
//        render();
    }//GEN-LAST:event_saveProjectButtonActionPerformed
    
    public void addLabelsBackToPanel() {
        for (JLabel label : this.currentBlockLabels) {
            this.mainBlockPanel.add(label);
        }
        this.mainBlockPanel.repaint();
    }
    public void loadData(String path) throws IOException, ClassNotFoundException {
        //remove all to prepare for new jlabels
        this.mainBlockPanel.removeAll(); 
        
        Project p = null;

        FileInputStream fileIn = new FileInputStream(path);
        ObjectInputStream in = new ObjectInputStream(fileIn);
            
        // Read the object and cast it back to the original class type
        p = (Project) in.readObject(); 
        System.out.println("Object deserialized successfully.");
        
        this.currentBlockLabels = p.getLabelList();
        this.currentBlocks = p.getBlockList();
        this.currentBlocksNames = p.getNameList();
        
        //load new jlabels
        addLabelsBackToPanel();
        
        render();
    }
    
    public void getAbsolutePathAndCreateFileChooser() {
        JFileChooser fileChooser = new JFileChooser();
        
        // Optional: Set the current directory (e.g., to the user's home directory)
        fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));

        // Show the "Open" dialog and capture the result
        int result = fileChooser.showOpenDialog(null); // 'null' centers the dialog on the screen

        // Check if the user selected a file (clicked 'Open')
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            System.out.println("Selected file: " + selectedFile.getAbsolutePath());
            
            //update files
            try {
                loadData(selectedFile.getAbsolutePath());
                
                String name = selectedFile.getName().substring(0, (int) selectedFile.getName().length()-4);
                
                setAdvice("'" + name + "' saved successfully.");
                saveProjectNameTextField.setText(name);
                render();
            } catch (IOException i) {
                i.printStackTrace();
                
                this.errorMessage = "file path and/or file not supported";
                render();
                
                return;
            } catch (ClassNotFoundException i) {
                i.printStackTrace();
            }
            
            // You can now use the 'selectedFile' object for further processing (e.g., reading its contents)
        } else {
            System.out.println("File selection cancelled by user.");
        }
    }
    
    public class FindProject implements Runnable {
        @Override
        public void run() {
            getAbsolutePathAndCreateFileChooser();
        }
    }
    private void findProjectButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_findProjectButtonActionPerformed
        // TODO add your handling code here:
        
        FindProject project = new FindProject();
        Thread projectThread = new Thread(project);
        
        projectThread.start();
    }//GEN-LAST:event_findProjectButtonActionPerformed
    
    
    
    public Robot getRobot() {
        return this.robot;
    }
    
    public void setSimulationThreadRunningToFalse() {
        this.isSimulationThreadRunning = false;
    }
    
    
    
    
    
    
    private void stopSimulationButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stopSimulationButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_stopSimulationButtonActionPerformed
    
    public class RunSimulationCurrentBlock implements Runnable {
        private boolean shouldRun;
        
        public RunSimulationCurrentBlock() {
            this.shouldRun = true;
        }
        public void stopRunning() {
            this.shouldRun = false;
        }
        
        @Override
        public void run() {
            if (getCurrentBlockIndex() != -1) {
                getCurrentBlock().execute(getRobot());
            }
            setSimulationThreadRunningToFalse();
            
            setAdvice("Simulation execution finished.");
            render();
        }
    }
    private void simulateCurrentPathwayButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_simulateCurrentPathwayButtonActionPerformed
        if (this.isSimulationThreadRunning) {
            this.errorMessage = "Simulation is already running.";
            render();
            return;
        }
        
        isSimulationThreadRunning = true;
        RunSimulationCurrentBlock simulation = new RunSimulationCurrentBlock();
        Thread simulationThread = new Thread(simulation);
        simulationThread.start();
    }//GEN-LAST:event_simulateCurrentPathwayButtonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addInstructionButton;
    private javax.swing.JButton addOperatorButton;
    private javax.swing.JLabel adviceOutputLabel;
    private javax.swing.JLabel currentElementOutput;
    private javax.swing.JLabel currentElementTypeOutput;
    private javax.swing.JButton endRecordingButton;
    private javax.swing.Box.Filler filler1;
    private javax.swing.JButton findProjectButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JPanel mainBlockPanel;
    private java.awt.Menu menu1;
    private java.awt.Menu menu2;
    private java.awt.Menu menu3;
    private java.awt.Menu menu4;
    private java.awt.MenuBar menuBar1;
    private java.awt.MenuBar menuBar2;
    private javax.swing.JTextField operationOrInstructionNameField;
    private javax.swing.JLabel outputErrorLabel;
    private javax.swing.JTextPane outputTextClickAndTypeInterruptInfoTextPlane;
    private javax.swing.JButton removeBlock;
    private javax.swing.JButton saveProjectButton;
    private javax.swing.JTextField saveProjectNameTextField;
    private javax.swing.JButton simulateCurrentPathwayButton;
    private javax.swing.JButton startRecordingButton;
    private javax.swing.JButton stopSimulationButton;
    private javax.swing.JList<String> validInstructionList;
    private javax.swing.JList<String> validOperationList;
    // End of variables declaration//GEN-END:variables
}
