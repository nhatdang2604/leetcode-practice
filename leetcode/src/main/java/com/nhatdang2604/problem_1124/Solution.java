package com.nhatdang2604.problem_1124;

import java.util.Arrays;

public class Solution {
    public int longestWPI(int[] hours) {
        
        int[] prefixSums = new int[hours.length + 1];
        Arrays.fill(prefixSums, 0);
        prefixSums[0] = 0;
        for (int i = 0; i < hours.length; ++i) {
            int point = hours[i] > 8 ? 1: -1;
            prefixSums[i + 1] = prefixSums[i] + point;
        }

        int maxLength = 0;
        for (int i = 1; i < prefixSums.length; ++i) {
            for (int j = 0; j < i; ++j) {
                boolean isWPI = (prefixSums[i] - prefixSums[j]) > 0;
                if (isWPI) {
                    int tmpLength = i - j;
                    if (maxLength < tmpLength) {
                        maxLength = tmpLength;
                    }

                    break;
                }
            }
        }

        return maxLength;
    }
}
 