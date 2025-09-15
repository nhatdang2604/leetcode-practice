package com.nhatdang2604.problem_347;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] ans = solution.topKFrequent(new int[]{1,2,1,2,1,2,3,1,3,2}, 2);
        for (int i: ans) {
            System.out.print(i + " ");
        }
    }
}