package com.nhatdang2604.problem_1124;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Solution solution = new Solution();

        int n = scanner.nextInt();
        int[] hours = new int[n];
        for (int i = 0; i < n; ++i) {
            hours[i] = scanner.nextInt();
        }
        System.out.println(solution.longestWPI(hours));
    }

    
}