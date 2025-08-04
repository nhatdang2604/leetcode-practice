package com.nhatdang2604.problem_409;

public class Solver {
    public int longestPalindrome(String input) {
        int[] occurenceByChar = new int[200];
        int start = (int)'A';
        int end = (int)'z';
        for (int i = start; i <= end; ++i) {
            occurenceByChar[i] = 0;
        }

        for (int i = 0; i < input.length(); ++i) {
            char curChar = input.charAt(i);
            int occurence = occurenceByChar[curChar];
            occurence++;
            occurenceByChar[curChar] = occurence;
        }

        int res = 0;
        int longestOdd = 0;
        int longestOddPos = -1;
        for (int i = start; i <= end; ++i) {
            int occurence = occurenceByChar[i];
            boolean isOdd = (occurence % 2 == 1);
            if (isOdd && (longestOdd < occurence)) {
                longestOdd = occurence;
                longestOddPos = i;
            }
        }

        for (int i = start; i <= end; ++i) {
            int occurence = occurenceByChar[i];
            boolean isEven = (occurence % 2 == 0);
            if (isEven) {
                res += occurence;
            } else if (i != longestOddPos) {
                res += occurence - 1;
            }
        }

        res+=longestOdd;
        
        return res;
    }
}
 