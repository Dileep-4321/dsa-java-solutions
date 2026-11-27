/**
 * Problem: Lowest Common Ancestor in a Binary Search Tree
 * Given a Binary Search Tree and two values p and q present in the tree, find their
 * lowest common ancestor (the deepest node that has both p and q as descendants).
 *
 * Explanation:
 * Exploit the BST ordering property iteratively from the root: if both p and q are smaller
 * than curr.val, descend left; if both are greater, descend right; otherwise curr is the
 * split point and therefore the lowest common ancestor.
 *
 * Time Complexity: O(h) — walks a single root-to-LCA path of length at most tree height h.
 * Space Complexity: O(1) — iterative traversal.
 *
 * Sample Input:
 *   BST root=6, p=2, q=8 -> LCA=6; p=2, q=4 -> LCA=2
 * Sample Output:
 *   6, 2
 */
public class LowestCommonAncestorBST {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, int p, int q) {
        TreeNode curr = root;
        while (curr != null) {
            if (p < curr.val && q < curr.val) {
                curr = curr.left;
            } else if (p > curr.val && q > curr.val) {
                curr = curr.right;
            } else {
                return curr;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(2);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);

        TreeNode lca1 = lowestCommonAncestor(root, 2, 8);
        TreeNode lca2 = lowestCommonAncestor(root, 2, 4);
        assert lca1 != null && lca1.val == 6;
        assert lca2 != null && lca2.val == 2;
        System.out.println("LCA(2,8)=" + lca1.val + ", LCA(2,4)=" + lca2.val);
    }
}
