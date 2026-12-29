package com.mentorly.leetcode.binarytree;

/** LeetCode 104. How many levels does the tree have? */
public class MaximumDepth {

    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        return 1 + Math.max(left, right);
    }
}
