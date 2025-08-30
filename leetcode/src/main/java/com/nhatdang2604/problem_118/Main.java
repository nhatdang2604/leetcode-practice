package com.nhatdang2604.problem_118;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Solution solution = new Solution();
    
        int n = scanner.nextInt();
        System.out.println(solution.generate(n));
    }
}