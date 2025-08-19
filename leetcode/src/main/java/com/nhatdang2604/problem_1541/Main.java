package com.nhatdang2604.problem_1541;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Solution solution = new Solution();

        String s = scanner.nextLine();
        System.out.println(solution.minInsertions(s));
    }

    
}