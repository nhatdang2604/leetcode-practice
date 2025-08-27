package com.codility.task_1_bracket;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Solution solution = new Solution();
    
        String s = scanner.nextLine();
        System.out.println(solution.solution(s));
    }
}