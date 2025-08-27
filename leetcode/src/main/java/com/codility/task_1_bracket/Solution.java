package com.codility.task_1_bracket;

import java.util.Stack;

public class Solution {
    public int solution(String s) {

        // Setup stack with s
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); ++i) {
            stack.push(s.charAt(i));
        }

        Stack<Character> tempStack = new Stack<>();
        while (!stack.isEmpty()) {
            Character currentChar = stack.pop();
            switch (currentChar) {
                case ')': tempStack.push('('); break;
                case ']': tempStack.push('['); break;
                case '}': tempStack.push('{'); break;
                default: break;
            }
            if (currentChar == ')' || currentChar == ']' || currentChar == '}') {
                continue;
            }

            // Edge case cover, when the input is not symmetric
            if (tempStack.isEmpty()) {
                return 0;
            }

            // currentChar must be '(', '[' or '{'
            Character tempChar = tempStack.pop();
            if (tempChar != currentChar) {
                return 0;
            }
        }

        return tempStack.isEmpty() ? 1: 0;
    }
}
 