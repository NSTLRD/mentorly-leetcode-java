package com.mentorly.leetcode.binarytree;

/** LeetCode 98. Is every value in the right place for a binary search tree? */
public class ValidateBinarySearchTree {

    public boolean isValidBST(TreeNode root) {
        return isInside(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean isInside(TreeNode node, long min, long max) {
        if (node == null) return true;
        if (node.val <= min || node.val >= max) return false;
        return isInside(node.left, min, node.val)
                && isInside(node.right, node.val, max);
    }
}
