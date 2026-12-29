package com.mentorly.leetcode.binarytree;

/** LeetCode 110, the homework. Do the two sides of every node have almost the same height? */
public class BalancedBinaryTree {

    private static final int UNBALANCED = -1;

    public boolean isBalanced(TreeNode root) {
        return height(root) != UNBALANCED;
    }

    private int height(TreeNode node) {
        if (node == null) return 0;
        int left = height(node.left);
        int right = height(node.right);
        if (left == UNBALANCED || right == UNBALANCED) return UNBALANCED;
        if (Math.abs(left - right) > 1) return UNBALANCED;
        return 1 + Math.max(left, right);
    }
}
