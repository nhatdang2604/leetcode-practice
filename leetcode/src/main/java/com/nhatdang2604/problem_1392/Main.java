package com.nhatdang2604.problem_1392;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Solver solver = new Solver();

        String s = scanner.nextLine();
        System.out.println(solver.longestPrefix(s));
    }

    
}