package com.nhatdang2604.problem_5;

public class Solver {
    public String longestPalindrome(String input) {
        int size = input.length();
        int[][] dp =  new int[size][size];
    
        // Fill with 0
        for (int i = 0; i < size; ++i) {
            for (int j = 0; j < size; ++j) {
                dp[i][j] = -1;
            }
        }

        // Fill dp[i][i] = 1
        for (int i = 0; i < size; ++i) {
            dp[i][i] = 1;
        }
        
        for (int i = 0; i < size - 1; ++i) {
            char cur = input.charAt(i);
            char next = input.charAt(i + 1);
            if (cur == next) {
                dp[i][i + 1] = 1;
            } else {
                dp[i][i + 1] = 0;
            }
        }

        for (int i = 1; i < size - 1; ++i) {
            int gap = 1;
            while (true) {
                int prev = i - gap;
                int next = i + gap;
                if (prev < 0 || gap >= size) {
                    break;
                }

                char charPrev = input.charAt(prev);
                char charNext = input.charAt(next);
                if (charPrev == charNext) {
                    dp[prev][next] = 1;
                    ++gap;
                } else {
                    break;
                }
            }
        }

        for (int i = 1; i < size - 2; ++i) {
            int gap = 1;
            while (true) {
                int prev = i - gap;
                int next = i + 1 + gap;
                if (prev < 0 || gap >= size) {
                    break;
                }

                char charPrev = input.charAt(prev);
                char charNext = input.charAt(next);
                if ((charPrev == charNext) && (dp[i][i+1] == 1)) {
                    dp[prev][next] = 1;
                    ++gap;
                } else {
                    break;
                }
            }
        }

        // Find the res
        int maxLength = 1;
        int x = 0;
        int y = 0;
        for (int i = 0; i < size; ++i) {
            for (int j = 0; j < size; ++j) {
                if (dp[i][j] == 1) {
                    int length = j - i + 1;
                    if (length > maxLength) {
                        maxLength = length;
                        x = i;
                        y = j;
                    }
                }
            }
        }

        return input.substring(x, x + maxLength);
    }
}
 