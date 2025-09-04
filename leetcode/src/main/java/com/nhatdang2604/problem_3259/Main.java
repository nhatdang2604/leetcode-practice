package com.nhatdang2604.problem_3259;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();
        long energy = solution.maxEnergyBoost(
            new int[]{4, 1, 1},
            new int[]{1, 1, 3}
        );
        System.out.println(energy);
    }
}