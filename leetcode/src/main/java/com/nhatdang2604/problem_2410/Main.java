package com.nhatdang2604.problem_2410;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Solution solution = new Solution();
    
        int[] players = {1,1,1};
        int[] trainers = {10};
        System.out.println(solution.matchPlayersAndTrainers(players, trainers));
    }
}