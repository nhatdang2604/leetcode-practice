package com.nhatdang2604.problem_5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        Solver solver = new Solver();
        System.out.println(solver.longestPalindrome(input));
    }

    
}