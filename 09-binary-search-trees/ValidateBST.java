/**
 * Problem: Validate Binary Search Tree
 * Given the root of a binary tree, determine if it is a strictly valid Binary Search Tree
 * (every node in the left subtree < node.val, every node in the right subtree > node.val).
 *
 * Explanation:
 * Pass valid exclusive bounds (min, max) down the recursion using Long to avoid 32-bit
 * integer boundary edge cases (Integer.MIN_VALUE / Integer.MAX_VALUE). Each left descent
 * tightens max to node.val; each right descent tightens min to node.val.
 *
 * Time Complexity: O(n) — inspects every node at most once.
 * Space Complexity: O(h) — recursion stack height h.
 *
 * Sample Input:
 *   Valid BST: [5, 3, 7, 2, 4, 6, 8]
 * Sample Output:
 *   true
 */
public class ValidateBST {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public static boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean validate(TreeNode node, long min, long max) {
        if (node == null) {
            return true;
        }
        if (node.val <= min || node.val >= max) {
            return false;
        }
        return validate(node.left, min, node.val) && validate(node.right, node.val, max);
    }

    public static void main(String[] args) {
        TreeNode valid = new TreeNode(5);
        valid.left = new TreeNode(3);
        valid.right = new TreeNode(7);
        valid.left.left = new TreeNode(2);
        valid.left.right = new TreeNode(4);

        TreeNode invalid = new TreeNode(5);
        invalid.left = new TreeNode(1);
        invalid.right = new TreeNode(4);
        invalid.right.left = new TreeNode(3);
        invalid.right.right = new TreeNode(6);

        assert isValidBST(valid);
        assert !isValidBST(invalid);
        System.out.println("ValidateBST -> valid=" + isValidBST(valid) + ", invalid=" + isValidBST(invalid));
    }
}
