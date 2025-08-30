package com.nhatdang2604.problem_2874;

public class Solution {
    public long maximumTripletValue(int[] nums) {
        int[] prefixMaxes = makePrefixMax(nums);
        int[] suffixMaxes = makeSuffixMax(nums);

        long[] triplets = new long[nums.length];
        triplets[0] = triplets[nums.length - 1] = 0;
        for (int i = 1; i < nums.length - 1; ++i) {
            triplets[i] = ((long)(prefixMaxes[i - 1] - nums[i])) * ((long) suffixMaxes[i + 1]);
        }

        long maxTriplet = 0;
        for (int i = 0; i < nums.length; ++i) {
            if (maxTriplet < triplets[i]) {
                maxTriplet = triplets[i];
            }
        }

        return maxTriplet;
    }

    private int[] makePrefixMax(int[] nums) {
        int[] prefixMaxes = new int[nums.length];
        prefixMaxes[0] = nums[0];
        for (int i = 1; i < nums.length; ++i) {
            prefixMaxes[i] = (nums[i] > prefixMaxes[i - 1]) ? nums[i] : prefixMaxes[i - 1];
        }

        return prefixMaxes;
    }

    private int[] makeSuffixMax(int[] nums) {
        int[] suffixMaxes = new int[nums.length];
        suffixMaxes[nums.length - 1] = nums[nums.length - 1];
        for (int i = nums.length - 2; i >= 0; --i) {
            suffixMaxes[i] = (nums[i] > suffixMaxes[i + 1]) ? nums[i] : suffixMaxes[i + 1];
        }

        return suffixMaxes;
    }
}
 