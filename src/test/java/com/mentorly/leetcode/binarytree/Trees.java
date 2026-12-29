package com.mentorly.leetcode.binarytree;

import java.util.ArrayDeque;
import java.util.Queue;

/** The trees used in the tests. */
final class Trees {

    private Trees() {
    }

    /**
     * The tree from the video.
     * <pre>
     *       8
     *      / \
     *     3   12
     *    / \
     *   1   6
     * </pre>
     */
    static TreeNode videoTree() {
        return of(8, 3, 12, 1, 6);
    }

    /** The same tree with 10 instead of 6. Every parent looks fine, but 10 is on the left of 8. */
    static TreeNode bstTrap() {
        return of(8, 3, 12, 1, 10);
    }

    /** Builds a tree level by level. A null means "no child here". */
    static TreeNode of(Integer... values) {
        if (values.length == 0) return null;

        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> parents = new ArrayDeque<>();
        parents.offer(root);
        for (int i = 1; i < values.length; i += 2) {
            TreeNode parent = parents.remove();
            parent.left = child(values, i, parents);
            parent.right = child(values, i + 1, parents);
        }
        return root;
    }

    private static TreeNode child(Integer[] values, int index, Queue<TreeNode> parents) {
        if (index >= values.length || values[index] == null) return null;

        TreeNode child = new TreeNode(values[index]);
        parents.offer(child);
        return child;
    }

    /** A tree where every node only has a right child: 1, 2, 3... */
    static TreeNode line(int nodes) {
        TreeNode root = null;
        for (int value = nodes; value >= 1; value--) {
            root = new TreeNode(value, null, root);
        }
        return root;
    }
}
