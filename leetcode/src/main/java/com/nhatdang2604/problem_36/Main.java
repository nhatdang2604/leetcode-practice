package com.nhatdang2604.problem_36;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Solution solution = new Solution();
    
        char[][] board = new char[9][9];
        for (int i = 0; i < 9; ++i) {
            for (int j = 0; j < 9; ++j) {
                board[i][j] = scanner.next().charAt(0);
            }
        }

        System.out.println(solution.isValidSudoku(board));
    }
}