package ValidParentheses;

import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        String s = "([])";
        System.out.println(isValid(s));
    }

    //Find matching pairs like "()","{}","[]", remove them from the string, repeat until no more changes
    //Time Complexity O(n^2) due to repeated scanning and string creation
    public static boolean isValidBruteForce(String s) {

        if (s.isEmpty()) {
            return false;
        }

        while (s.contains("()") || s.contains("{}") || s.contains("[]")) {
            s = s.replace("()", "")
                    .replace("{}", "")
                    .replace("[]", "");
        }

        return s.isEmpty();
    }

    //Push opening brackets, when you see a closing bracket, check if it matches the top of the stack
    //Time complexity O(n) since each character is visited once
    //Space Complexity: O(n) since in the worst case, the stack stores n/2 characters -> O(n)
    public static boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            }
            else {
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if ((c == ')' && top != '(') ||
                    (c == '}' && top != '{') ||
                    (c == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

}
