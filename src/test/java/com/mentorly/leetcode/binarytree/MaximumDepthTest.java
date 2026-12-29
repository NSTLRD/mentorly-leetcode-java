package com.mentorly.leetcode.binarytree;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MaximumDepthTest {

    private final MaximumDepth solution = new MaximumDepth();

    @Test
    void emptyTreeHasNoLevels() {
        assertEquals(0, solution.maxDepth(null));
    }

    @Test
    void singleNodeIsOneLevel() {
        assertEquals(1, solution.maxDepth(Trees.of(8)));
    }

    @Test
    void videoTreeHasThreeLevels() {
        assertEquals(3, solution.maxDepth(Trees.videoTree()));
    }

    @Test
    void inALineEveryNodeIsALevel() {
        assertEquals(1_000, solution.maxDepth(Trees.line(1_000)));
    }

    @Test
    void aMillionNodesInALineOverflowTheCallStack() {
        TreeNode line = Trees.line(1_000_000);

        assertThrows(StackOverflowError.class, () -> solution.maxDepth(line));
    }
}
