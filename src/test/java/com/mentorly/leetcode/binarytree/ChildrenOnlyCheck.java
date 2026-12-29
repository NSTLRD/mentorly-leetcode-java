package com.mentorly.leetcode.binarytree;

/** Wrong on purpose: the common mistake in LeetCode 98. It only compares a node with its children. */
class ChildrenOnlyCheck {

    boolean isValidBST(TreeNode root) {
        if (root == null) return true;
        if (root.left != null && root.left.val >= root.val) return false;
        if (root.right != null && root.right.val <= root.val) return false;
        return isValidBST(root.left) && isValidBST(root.right);
    }
}
