/**
 * Problem: Maximum Depth of Binary Tree
 * Given the root of a binary tree, return its maximum depth (the number of nodes along
 * the longest path from the root node down to the farthest leaf node).
 *
 * Explanation:
 * Apply post-order DFS recursion: the depth of an empty tree is 0, and for any non-null
 * node the depth is 1 + max(maxDepth(left), maxDepth(right)).
 *
 * Time Complexity: O(n) — visits every node once.
 * Space Complexity: O(h) — recursion stack proportional to tree height h (O(log n) balanced, O(n) skewed).
 *
 * Sample Input:
 *   Tree: [3, 9, 20, null, null, 15, 7]
 * Sample Output:
 *   3
 */
public class MaximumDepthOfBinaryTree {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public static int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        int depth = maxDepth(root);
        assert depth == 3;
        assert maxDepth(null) == 0;
        System.out.println("MaximumDepthOfBinaryTree -> " + depth);
    }
}
