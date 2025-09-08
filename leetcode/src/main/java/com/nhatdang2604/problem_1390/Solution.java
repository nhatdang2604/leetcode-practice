package com.nhatdang2604.problem_1390;

public class Solution {
    private int sumBuffer = 0;

    public int sumFourDivisors(int[] nums) {
        int sum = 0;
        for (int i = 0; i < nums.length; ++i) {
            sumBuffer = 0;
            if (hasFourDivisor(nums[i])) {
                sum += sumBuffer;
            }
        }

        return sum;
    }

    private boolean hasFourDivisor(int num) {
        int counter = 0;
        for (int i = 1; i*i <= num; ++i) {
            if (num % i == 0) {
                int divisor1 = i;
                int divisor2 = num/i;
                if (divisor1 == divisor2) {
                    sumBuffer += divisor1;
                    counter+=1;
                } else {
                    sumBuffer += divisor1;
                    sumBuffer += divisor2;
                    counter+=2;
                }
            }

            if (counter > 4) {
                return false;
            }
        }

        return counter == 4;
    }
}