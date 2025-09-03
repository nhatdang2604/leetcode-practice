package com.nhatdang2604.problem_3185;

import java.util.Arrays;

public class Solution {
    public long countCompleteDayPairs(int[] hours) {

        int[] modulos = new int[24];
        Arrays.fill(modulos, 0);

        for (int hour: hours) {
            ++modulos[hour%24];
        }

        long res = 0;
        res += (long)(((long)modulos[0] * (long)(modulos[0] - 1))/2);
        res += (long)(((long)modulos[12] * (long)(modulos[12] - 1))/2);
        for (int i = 1; i < 12; ++i) {
            res += (long)modulos[i] * (long)modulos[24 - i];
        }

        return res;
    }
}