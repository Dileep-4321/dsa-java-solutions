import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Problem: 3Sum
 * Difficulty: Medium
 * Given an integer array nums, return all unique triplets [nums[i], nums[j], nums[k]]
 * such that i != j != k and nums[i] + nums[j] + nums[k] == 0.
 *
 * Approach: Sorting + Converging Two Pointers with Duplicate Skipping
 * Explanation:
 * Sort nums in ascending order. Fix nums[i] (skipping duplicate anchor values and stopping
 * early if nums[i] > 0) and run a two-pointer search on [i+1, n-1] for pairs summing to
 * -nums[i], skipping duplicate left/right values on every match.
 *
 * Time Complexity: O(n^2) — O(n log n) sort + O(n^2) nested two-pointer scans.
 * Space Complexity: O(1) auxiliary (excluding output list and sort stack).
 * Edge Cases: Fewer than 3 elements, all zeros [0,0,0,0], no valid triplets.
 *
 * Sample Input:
 *   nums = [-1, 0, 1, 2, -1, -4]
 * Sample Output:
 *   [[-1, -1, 2], [-1, 0, 1]]
 */
public class ThreeSum {
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length < 3) {
            return result;
        }
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(List.of(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        List<List<Integer>> ans = threeSum(new int[]{-1, 0, 1, 2, -1, -4});
        assert ans.equals(List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)));
        assert threeSum(new int[]{0, 0, 0, 0}).equals(List.of(List.of(0, 0, 0)));
        System.out.println("ThreeSum -> " + ans);
    }
}
