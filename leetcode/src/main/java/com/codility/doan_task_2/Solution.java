package com.codility.doan_task_2;

import java.util.Arrays;

public class Solution {
    public int solution(int[] a) {
        boolean[][] digitCheckMap = new boolean[a.length][10];
        for (int i = 0; i < a.length; ++i) {
            for (int j = 0; j < 10; ++j) {
                digitCheckMap[i][j] = false;
            }
        }

        for (int i = 0; i < a.length; ++i) {
            int temp = a[i];

            //Edge case
            if (temp == 0) {
                digitCheckMap[0][0] = true;
                continue;
            }

            while (temp > 0) {
                int digit = temp % 10;
                digitCheckMap[i][digit] = true;
                temp = temp/10;
            }
        }

        int[] counters = new int[a.length];
        Arrays.fill(counters, 0);
        for (int i = 0; i < a.length; ++i) {
            for (int j = 0; j < 10; ++j) {
                if (digitCheckMap[i][j]) {
                    ++counters[i];
                }
            }
        }

        int maxLength = 0;
        int tempLength = 0;
        boolean[] digitCheck = new boolean[10];
        for (int i = 0; i < a.length; ++i) {
            
            if (counters[i] > 2) {
                Arrays.fill(digitCheck, false);
                tempLength = 0;
                continue;
            }

            digitCheck = makeNewDigitCheck(digitCheck, digitCheckMap[i]);
            if (countCurrentDigitCheck(digitCheck) > 2) {
                Arrays.fill(digitCheck, false);
                tempLength = 0;
                continue;
            }

            tempLength++;
            if (maxLength < tempLength) {
                maxLength = tempLength;
            }
        }

        return maxLength;
    }

    private int countCurrentDigitCheck(boolean[] digitCheck) {
        int count = 0;
        for (int i = 0; i < 10; ++i) {
            if (digitCheck[i]) {
                ++count;
            }
        }

        return count;
    }

    private boolean[] makeNewDigitCheck(boolean[] digitCheck, boolean[] digitMapOfAnElem) {
        for (int i = 0; i < 10; ++i) {
            if (digitMapOfAnElem[i]) {
                digitCheck[i] = true;
            }
        }

        return digitCheck;
    }
}
 