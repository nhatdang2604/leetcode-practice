package com.nhatdang2604.problem_1743;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] arr = solution.restoreArray(new int[][]{
            new int[]{100000, -100000}
        });

        for (int i = 0; i < arr.length; ++i) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}