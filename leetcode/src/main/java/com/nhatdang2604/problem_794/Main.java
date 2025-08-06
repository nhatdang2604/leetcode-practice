package com.nhatdang2604.problem_794;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Solver solver = new Solver();
        
        String[] board = new String[3];
        for (int i = 0; i < 2; ++i) {
            board[i] = scanner.nextLine();
        }
    
        System.out.println(solver.validTicTacToe(board));
    }

    
}