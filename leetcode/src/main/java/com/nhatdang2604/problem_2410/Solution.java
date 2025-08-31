package com.nhatdang2604.problem_2410;

import java.util.Arrays;

public class Solution {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers);

        int res = 0;
        int playerPtr = 0;
        for (int trainer: trainers) {
            // Out of bound
            if (!(playerPtr < players.length)) {
                break;
            }

            if (trainer >= players[playerPtr]) {
                ++res;
                ++playerPtr;
            }
        }

        return res;
    }
}