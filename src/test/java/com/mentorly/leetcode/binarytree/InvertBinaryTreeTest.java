package com.mentorly.leetcode.binarytree;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;
import org.junit.jupiter.api.Test;

class InvertBinaryTreeTest {

    private final InvertBinaryTree solution = new InvertBinaryTree();
    private final LevelOrderTraversal levels = new LevelOrderTraversal();

    @Test
    void emptyTreeStaysEmpty() {
        assertNull(solution.invertTree(null));
    }

    @Test
    void singleNodeIsItsOwnMirror() {
        assertEquals(List.of(List.of(8)), levels.levelOrder(solution.invertTree(Trees.of(8))));
    }

    @Test
    void everyLevelIsReversed() {
        TreeNode mirror = solution.invertTree(Trees.videoTree());

        assertEquals(List.of(List.of(8), List.of(12, 3), List.of(6, 1)), levels.levelOrder(mirror));
    }

    @Test
    void aLineToTheRightBecomesALineToTheLeft() {
        TreeNode mirror = solution.invertTree(Trees.line(3));

        assertNull(mirror.right);
        assertEquals(2, mirror.left.val);
        assertNull(mirror.left.right);
        assertEquals(3, mirror.left.left.val);
    }
}
