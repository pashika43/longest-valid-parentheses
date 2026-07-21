import java.util.Stack;

public class Solution {

    public static int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLength = Math.max(maxLength, i - stack.peek());
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
      //output is 2 
        System.out.println(longestValidParentheses("(()"));   
      // output is 4
        System.out.println(longestValidParentheses(")()())")); 
      // output is 0 
        System.out.println(longestValidParentheses(""));         
    }
}
