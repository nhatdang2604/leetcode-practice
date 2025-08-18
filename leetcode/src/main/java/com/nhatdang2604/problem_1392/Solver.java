package com.nhatdang2604.problem_1392;

public class Solver {
    public String longestPrefix(String s)
    {
        if (s.length() == 0 || s.length() == 1) {
            return "";
        }

        long radix = 26 + 1;
        long modulo = 1000000007; // prime
        long coefficient = 1;
        long prefixSum = 0;
        long suffixSum = 0;
        int prefixPos = -1;
        int suffixPos = s.length();
        int prefixPosThatHasAnswer = -1;
        while ((prefixPos < s.length() - 1) && (suffixPos > 1)) {
            prefixPos++;
            char prefixChar = s.charAt(prefixPos);
            prefixSum = (prefixSum * radix + calcDelta(prefixChar)) % modulo;

            suffixPos--;
            char suffixChar = s.charAt(suffixPos);
            suffixSum = (suffixSum + coefficient * calcDelta(suffixChar)) % modulo;

            coefficient = (coefficient * radix) % modulo;

            if (prefixSum == suffixSum) {
                prefixPosThatHasAnswer = prefixPos;
            }
        }

        if (-1 == prefixPosThatHasAnswer) {
            return "";
        }
    
        return s.substring(0, prefixPosThatHasAnswer + 1);
    }

    private long calcDelta(char character)
    {
        return (long) ((int) (character) - (int) 'a');
    }
}
 