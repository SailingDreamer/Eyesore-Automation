package com.mycompany.guidesign.helpers;

import com.mycompany.guidesign.blocks.*;

public class TreeNode {
    private TreeNode left;
    private TreeNode right;
    private BlockOperation operation;

    public TreeNode (BlockOperation operation, TreeNode left) {
        this.operation = operation;
        this.left = left;
    }

//    public TreeNode (BlockIf) {
//        
//    }

    
}