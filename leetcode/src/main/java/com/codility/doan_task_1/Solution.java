package com.codility.doan_task_1;

public class Solution {
    public int solution(int[] a) {
        int[] digitSums = new int[a.length];
        for (int i = 0; i < a.length; ++i) {
            digitSums[i] = calcSumDigit(a[i]);
        }

        int firstIndexToReplace = 0;
        int minDelta = digitSums[firstIndexToReplace] - a[firstIndexToReplace];
        for (int i = 0; i < a.length; ++i) {
            int delta = digitSums[i] - a[i];
            if (minDelta > delta) {
                minDelta = delta;
                firstIndexToReplace = i;
            }
        }

        // Replace the first index
        a[firstIndexToReplace] = digitSums[firstIndexToReplace];
        digitSums[firstIndexToReplace] = calcSumDigit(a[firstIndexToReplace] );
        //printDebug(a);

        int secondIndexToReplace = 0;
        minDelta = digitSums[secondIndexToReplace] - a[secondIndexToReplace];
        for (int i = 0; i < a.length; ++i) {
            int delta = digitSums[i] - a[i];
            if (minDelta > delta) {
                minDelta = delta;
                secondIndexToReplace = i;
            }
        }

        a[secondIndexToReplace] = digitSums[secondIndexToReplace];
        //printDebug(a);

        // Calc final sum
        int res = 0;
        for (int i: a) {
            res += i;
        }

        return res;
    }

    private int calcSumDigit(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit;
            n = n/10;
        }

        return sum;
    }

    private void printDebug(int[] a) {
        for (int i = 0; i < a.length; ++i) { 
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
}
 