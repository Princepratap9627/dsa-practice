import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Checks whether brackets '()', '{}', '[]' are validly matched and nested in O(n) time.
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
        System.out.println("()[]{}: " + isValid("()[]{}"));
        System.out.println("([)] : " + isValid("([)]"));
    }
}
