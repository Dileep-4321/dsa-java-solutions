import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Valid Parentheses
 * Given a string containing '(', ')', '{', '}', '[', and ']', determine if the
 * input string has properly matched and nested brackets.
 *
 * Explanation:
 * Push the expected closing bracket onto a stack whenever an opening bracket is seen.
 * For any closing bracket, verify the stack is non-empty and its top equals the character.
 * The string is valid iff the stack is empty at the end.
 *
 * Time Complexity: O(n) — each character is pushed/popped at most once.
 * Space Complexity: O(n) — stack holds up to n brackets.
 *
 * Sample Input:
 *   s = "({[]})"
 * Sample Output:
 *   true
 */
public class ValidParentheses {
    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else if (stack.isEmpty() || stack.pop() != c) {
                return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        boolean res = isValid("({[]})");
        assert res;
        assert !isValid("([)]");
        System.out.println("ValidParentheses(\"({[]})\") -> " + res);
    }
}
