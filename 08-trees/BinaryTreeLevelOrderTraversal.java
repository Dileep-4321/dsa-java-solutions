import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * Problem: Binary Tree Level Order Traversal (BFS)
 * Given the root of a binary tree, return the level-by-level traversal of its node values
 * from left to right.
 *
 * Explanation:
 * Enqueue the root node into a FIFO queue. For each level, snapshot queue.size() so
 * we process exactly the nodes belonging to that depth while enqueueing their children
 * for the next level.
 *
 * Time Complexity: O(n) — visits every node once.
 * Space Complexity: O(w) — queue holds at most the maximum width w of the tree (O(n) worst case).
 *
 * Sample Input:
 *   Tree: [3, 9, 20, null, null, 15, 7]
 * Sample Output:
 *   [[3], [9, 20], [15, 7]]
 */
public class BinaryTreeLevelOrderTraversal {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) {
            return levels;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            levels.add(level);
        }
        return levels;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        List<List<Integer>> res = levelOrder(root);
        assert res.equals(List.of(List.of(3), List.of(9, 20), List.of(15, 7)));
        System.out.println("LevelOrder -> " + res);
    }
}
