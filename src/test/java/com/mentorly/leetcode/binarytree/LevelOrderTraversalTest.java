package com.mentorly.leetcode.binarytree;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class LevelOrderTraversalTest {

    private final LevelOrderTraversal solution = new LevelOrderTraversal();

    @Test
    void emptyTreeHasNoLevels() {
        assertEquals(List.of(), solution.levelOrder(null));
    }

    @Test
    void singleNodeIsOneLevel() {
        assertEquals(List.of(List.of(8)), solution.levelOrder(Trees.of(8)));
    }

    @Test
    void videoTreeIsGroupedByLevel() {
        assertEquals(List.of(List.of(8), List.of(3, 12), List.of(1, 6)),
                solution.levelOrder(Trees.videoTree()));
    }

    @Test
    void inALineEveryNodeIsALevel() {
        assertEquals(List.of(List.of(1), List.of(2), List.of(3)), solution.levelOrder(Trees.line(3)));
    }

    @Test
    void aMillionNodesInALineAreFineForAQueue() {
        assertEquals(1_000_000, solution.levelOrder(Trees.line(1_000_000)).size());
    }
}
