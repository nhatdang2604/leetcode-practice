package com.nhatdang2604.problem_2944;

public class Solution {
    public int minimumCoins(int[] prices) {
        int n = prices.length;
        int[] dp = new int[n];

        if (n == 1) {
            return prices[0];
        }

        dp[0] = prices[0];
        dp[1] = dp[0];
        for (int i = 2; i < n; ++i) {
            int min = dp[i - 1] + prices[i];
            for (int j = i/2; j < i; ++j) {
               min = Math.min(min, dp[j - 1] + prices[j]);
            }
            dp[i] = min;
        }
        return dp[n - 1];
    }
}