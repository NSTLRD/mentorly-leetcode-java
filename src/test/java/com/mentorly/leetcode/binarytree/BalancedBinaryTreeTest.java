package com.mentorly.leetcode.binarytree;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BalancedBinaryTreeTest {

    private final BalancedBinaryTree solution = new BalancedBinaryTree();

    @Test
    void emptyTreeIsBalanced() {
        assertTrue(solution.isBalanced(null));
    }

    @Test
    void singleNodeIsBalanced() {
        assertTrue(solution.isBalanced(Trees.of(8)));
    }

    @Test
    void videoTreeIsBalanced() {
        assertTrue(solution.isBalanced(Trees.videoTree()));
    }

    @Test
    void aLineOfThreeIsNotBalanced() {
        assertFalse(solution.isBalanced(Trees.line(3)));
    }

    @Test
    void theProblemCanBeBelowTheRoot() {
        // The root has 4 levels on each side, but the nodes 2 and 3 are lines.
        assertFalse(solution.isBalanced(Trees.of(1, 2, 3, 4, null, null, 5, 6, null, null, 7)));
    }
}
