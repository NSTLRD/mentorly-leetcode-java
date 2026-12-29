# Mentorly LeetCode in Java

LeetCode problems solved in plain Java 25, with tests. Each topic has its own package, and each problem has its own class.

This is the code from the "LeetCode in Java" videos on [Mentorly](https://www.youtube.com/@Mentorly-e3b).

## Run the tests

You need Java 25 and Maven.

```bash
mvn test
```

## Binary trees

Package `com.mentorly.leetcode.binarytree`. Every example uses the same tree:

```
      8
     / \
    3   12
   / \
  1   6
```

### Three questions for any tree problem

1. **What is the base case?** Usually the empty tree, `null`.
2. **What do I ask each side?** The same question, for a smaller tree. Trust the answer.
3. **How do I combine the answers?** One line for this node.

If the problem talks about levels, use a queue instead.

| Problem | Base case | Ask each side | Combine |
|---|---|---|---|
| [104. Maximum Depth](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | `null` has 0 levels | How deep are you? | `1 + max(left, right)` |
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | `null` stays `null` | Give me your mirror image | Put each answer on the opposite side |
| [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | `null` is valid | Are you valid inside these limits? | Both must say yes |
| [102. Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | A queue, one level at a time | | |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Homework | | |

### Maximum Depth: `MaximumDepth`

The number of levels is this node plus the deeper side. An empty tree has 0 levels, so a leaf gets `1 + max(0, 0) = 1`.

### Invert Binary Tree: `InvertBinaryTree`

Ask both sides for their mirror image, then swap them. Save both answers before you change the node: if you write `root.left` first, the original left side is lost.

### Level Order Traversal: `LevelOrderTraversal`

The queue holds the nodes that are waiting. Read `queue.size()` once, before the loop: that is the size of the current level. Inside the loop the queue is already receiving the next one.

### Validate Binary Search Tree: `ValidateBinarySearchTree`

Comparing a node with its children is not enough. Here every parent looks right, but 10 is on the left side of 8:

```
      8
     / \
    3   12
   / \
  1   10
```

`ChildrenOnlyCheck`, in the test folder, makes that mistake and accepts this tree. The solution gives every node a minimum and a maximum. Going left lowers the maximum, and going right raises the minimum.

The limits are `long`, because a node can hold `Integer.MIN_VALUE` or `Integer.MAX_VALUE`. With `int` limits, a valid tree with one of those values would be rejected.

### Homework: `BalancedBinaryTree`

Try it before you open the class. Hint: each side can give you its height, and -1 can mean "I am already unbalanced".

### Complexity

`n` is the number of nodes, `h` the height and `w` the widest level.

| Solution | Time | Extra space |
|---|---|---|
| Recursion (104, 226, 98, 110) | O(n) | O(h), the call stack |
| Queue (102) | O(n) | O(w), the queue |

In a balanced tree, `h` is about log n. If the tree is a line, `h` is n: the tests show that a line of one million nodes overflows the call stack in Java, while the queue has no problem with it.

The space does not count the list that Level Order returns.
