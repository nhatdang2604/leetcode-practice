package com.nhatdang2604.problem_2438;

public class Solution {
    public long zeroFilledSubarray(int[] nums) {
        long res = 0;
        long subZeroCount = 0;

        for (int i = 0; i < nums.length; ++i) {
            if (0 == nums[i]) {
                ++subZeroCount;
                continue;
            }

            long subArrayCount = ((int) subZeroCount % 2 == 0)
                ? (subZeroCount / 2) * (subZeroCount + 1)
                : ((subZeroCount + 1)/2) * subZeroCount;

            res += subArrayCount;
            subZeroCount = 0;
        }

        // May be there are the final sub range need to add
        long subArrayCount = ((int) subZeroCount % 2 == 0)
            ? (subZeroCount / 2) * (subZeroCount + 1)
            : ((subZeroCount + 1)/2) * subZeroCount;

        res += subArrayCount;
        
        return res;
    }
}