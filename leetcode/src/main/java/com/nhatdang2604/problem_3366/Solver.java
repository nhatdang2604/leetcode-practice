package com.nhatdang2604.problem_3366;

public class Solver {
    public int minArraySum(int[] nums, int k, int op1, int op2) {
        int size = nums.length;
        int[][][] dp = new int[size + 1][op1 + 1][op2 + 1];
    
        //Border case 1
        dp[0][0][0] = nums[0];
        for (int i = 1; i < size; ++i) {
            dp[i][0][0] = dp[i - 1][0][0] + nums[i];
        }

        //Border case 2
        for (int x = 0; x <= op1; ++x) {
            int afterApplyNothing = nums[0];
            int afterApplyOp1 = nums[0] - nums[0]/2; 
            boolean canApplyOp1 = (x > 0);
            dp[0][x][0] = canApplyOp1
                ? Math.min(afterApplyNothing, afterApplyOp1)
                : afterApplyNothing;
        }

        //Border case 3
        for (int y = 0; y <= op2; ++y) {
            int afterApplyNothing = nums[0];
            int afterApplyOp2 = nums[0] - k; 
            boolean canApplyOp2 = (y > 0) && (nums[0] >= k);
            dp[0][0][y] = canApplyOp2
                ? Math.min(afterApplyNothing, afterApplyOp2)
                : afterApplyNothing;
        }

        // Border case 4
        for (int i = 1; i < size; ++i) {
            for (int x = 1; x <= op1; ++x) {
                int afterApplyNothing = dp[i-1][x][0] + nums[i];
                int afterApplyOp1 = dp[i-1][x-1][0] + nums[i] - nums[i]/2;
                dp[i][x][0] = Math.min(afterApplyNothing, afterApplyOp1);
            }
        }

        // Border case 5
        for (int i = 1; i < size; ++i) {
            for (int y = 1; y <= op2; ++y) {
                int afterApplyNothing = dp[i-1][0][y] + nums[i];
                int afterApplyOp2 = dp[i-1][0][y-1] + nums[i] - k;
                boolean canApplyOp2 = (nums[i] >= k);
                dp[i][0][y] = canApplyOp2
                    ? Math.min(afterApplyNothing, afterApplyOp2)
                    : afterApplyNothing;
            }
        }

        // Border case 7
        for (int x = 1; x <= op1; ++x) {
            for (int y = 1; y <= op2; ++y) {
                boolean canApplyOp2      = (nums[0] >= k);
                boolean canApplyOp1Then2 = ((nums[0] - (nums[0]/2)) >= k);
                boolean canApplyOp2Then1 = canApplyOp2;

                int afterApplyNothing  = nums[0];
                int afterApplyOp1      = nums[0] - nums[0]/2;
                int afterApplyOp2      = nums[0] - k;
                int afterApplyOp1Then2 = nums[0] - nums[0]/2 - k;
                int afterApplyOp2Then1 = nums[0] - k - (nums[0] - k)/2;
                
                int min = Math.min(afterApplyNothing, afterApplyOp1);
                if (canApplyOp2) {
                    min = Math.min(min, afterApplyOp2);
                }
                if (canApplyOp1Then2) {
                    min = Math.min(min, afterApplyOp1Then2);
                }
                if (canApplyOp2Then1) {
                    min = Math.min(min, afterApplyOp2Then1);
                }

                dp[0][x][y] = min;
            }
        }

        for (int i = 1; i < size; ++i) {
            for (int x = 1; x <= op1; ++x) {
                for (int y = 1; y <= op2; ++y) { 
                    boolean canApplyOp2      = (nums[i] >= k);
                    boolean canApplyOp1Then2 = ((nums[i] - (nums[i]/2)) >= k);
                    boolean canApplyOp2Then1 = canApplyOp2;

                    int afterApplyNothing  = dp[i-1][x][y] + nums[i];
                    int afterApplyOp1      = dp[i-1][x-1][y] + nums[i] - nums[i]/2;
                    int afterApplyOp2      = dp[i-1][x][y-1] + nums[i] - k;
                    int afterApplyOp1Then2 = dp[i-1][x-1][y-1] + nums[i] - nums[i]/2 - k;
                    int afterApplyOp2Then1 = dp[i-1][x-1][y-1] + nums[i] - k - (nums[i] - k)/2;
                    
                    int min = Math.min(afterApplyNothing, afterApplyOp1);
                    if (canApplyOp2) {
                        min = Math.min(min, afterApplyOp2);
                    }
                    if (canApplyOp1Then2) {
                        min = Math.min(min, afterApplyOp1Then2);
                    }
                    if (canApplyOp2Then1) {
                        min = Math.min(min, afterApplyOp2Then1);
                    }

                    dp[i][x][y] = min;
                }
            }
        }

        return dp[size - 1][op1][op2];
    }
}
 