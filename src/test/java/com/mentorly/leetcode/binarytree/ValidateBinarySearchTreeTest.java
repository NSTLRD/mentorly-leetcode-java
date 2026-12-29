package com.mentorly.leetcode.binarytree;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidateBinarySearchTreeTest {

    private final ValidateBinarySearchTree solution = new ValidateBinarySearchTree();

    @Test
    void emptyTreeIsValid() {
        assertTrue(solution.isValidBST(null));
    }

    @Test
    void singleNodeIsValid() {
        assertTrue(solution.isValidBST(Trees.of(8)));
    }

    @Test
    void videoTreeIsValid() {
        assertTrue(solution.isValidBST(Trees.videoTree()));
    }

    @Test
    void sortedLineIsValid() {
        assertTrue(solution.isValidBST(Trees.line(1_000)));
    }

    @Test
    void comparingOnlyWithTheChildrenMissesTheTrap() {
        assertTrue(new ChildrenOnlyCheck().isValidBST(Trees.bstTrap()));
        assertFalse(solution.isValidBST(Trees.bstTrap()));
    }

    @Test
    void repeatedValuesAreNotValid() {
        assertFalse(solution.isValidBST(Trees.of(8, 8)));
        assertFalse(solution.isValidBST(Trees.of(8, null, 8)));
    }

    @Test
    void extremeValuesAreValid() {
        assertTrue(solution.isValidBST(Trees.of(Integer.MIN_VALUE)));
        assertTrue(solution.isValidBST(Trees.of(Integer.MAX_VALUE)));
        assertTrue(solution.isValidBST(Trees.of(0, Integer.MIN_VALUE, Integer.MAX_VALUE)));
    }
}
