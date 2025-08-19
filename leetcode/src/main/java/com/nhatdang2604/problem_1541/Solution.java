package com.nhatdang2604.problem_1541;

import java.util.Stack;

public class Solution {
    public int minInsertions(String s) {
        int sum = 0;
        int res = 0;
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); ++i) {
            stack.push(s.charAt(i));
        }
        
        while (!stack.isEmpty())
        {
            char top = stack.pop();
             if (top == '(') {
                sum--;
                if (sum < 0) { // Missing '))'
                    res += 2; // Add '))'
                    sum++;    // Because adding '))'
                    continue;
                }
            }

            if (top == ')') {
                sum++; //Assume that we have a complete '))'
                if (stack.isEmpty()) { // Need to insert a missing ')'
                   res++;  // Insert missing ')'
                   continue;
                }

                char nextTop = stack.peek();
                if (nextTop == ')') {
                    stack.pop(); // Remove the next ')' to complete the '))'
                    continue;
                }

                if (nextTop == '(') { // Invalid, we want to see the next ')', not '('
                    res++;
                    continue;
                }
            }
        }
        
        //After adding to complete the '))', there are some '(' we need to add to fullfill the parenthesises
        res += sum;

        return res;
    }
}