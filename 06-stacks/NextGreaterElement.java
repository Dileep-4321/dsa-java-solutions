import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Problem: Next Greater Element
 * For each element in an array, find the first greater element to its right.
 * If no greater element exists, output -1 for that index.
 *
 * Explanation:
 * Use a monotonic decreasing stack storing indices whose next greater element has not
 * yet been found. When the current value exceeds nums[stack.peek()], pop that index and
 * record the current value as its next greater element.
 *
 * Time Complexity: O(n) — each index is pushed and popped at most once.
 * Space Complexity: O(n) — stack and output array.
 *
 * Sample Input:
 *   nums = [4, 5, 2, 10, 8]
 * Sample Output:
 *   [5, 10, 10, -1, -1]
 */
public class NextGreaterElement {
    public static int[] nextGreater(int[] nums) {
        int[] result = new int[nums.length];
        Arrays.fill(result, -1);
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            while (!stack.isEmpty() && nums[i] > nums[stack.peek()]) {
                result[stack.pop()] = nums[i];
            }
            stack.push(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 2, 10, 8};
        int[] ans = nextGreater(nums);
        assert Arrays.equals(ans, new int[]{5, 10, 10, -1, -1});
        System.out.println("NextGreaterElement(" + Arrays.toString(nums) + ") -> " + Arrays.toString(ans));
    }
}
