package Stacks;

import java.util.Stack;

public class ValidParenthesis {

    public static boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for(char ch : s.toCharArray()) {
            if(ch == '[' || ch == '(' || ch == '{') stack.push(ch);
            else {
                if(stack.isEmpty()) return false;
                if(ch == ']' && stack.peek() != '[') return false;
                if(ch == ')' && stack.peek() != '(') return false;
                if(ch == '}' && stack.peek() != '{') return false;
                stack.pop();
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String s = "[()]";
        System.out.println(isValid(s));
    }

}
