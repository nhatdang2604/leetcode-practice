package com.nhatdang2604.problem_3366;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Solver solver = new Solver();

        int n = scanner.nextInt();
        int[] nums = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            int buffer = scanner.nextInt();
            nums[i] = buffer;
        }

        int k = scanner.nextInt();
        int op1 = scanner.nextInt();
        int op2 = scanner.nextInt();

        System.out.println(solver.minArraySum(nums, k, op1, op2));
    }

    
}