import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Generate All Subsets (Power Set)
 * Given an integer array nums of unique elements, return all possible subsets (the power set).
 *
 * Explanation:
 * Use depth-first backtracking: at each recursion frame, record a snapshot of the current
 * subset, then iterate over remaining indices i..n-1, choosing nums[i], recursing to i+1,
 * and backtracking by removing nums[i].
 *
 * Time Complexity: O(n * 2^n) — 2^n subsets, each copied in up to O(n) time.
 * Space Complexity: O(n) auxiliary recursion + path buffer (excluding output list).
 *
 * Sample Input:
 *   nums = [1, 2, 3]
 * Sample Output:
 *   [[], [1], [1, 2], [1, 2, 3], [1, 3], [2], [2, 3], [3]]
 */
public class GenerateSubsets {
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] nums, int start, List<Integer> path, List<List<Integer>> result) {
        result.add(new ArrayList<>(path));
        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            backtrack(nums, i + 1, path, result);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> res = subsets(new int[]{1, 2, 3});
        assert res.size() == 8;
        System.out.println("GenerateSubsets([1, 2, 3]) -> " + res);
    }
}
