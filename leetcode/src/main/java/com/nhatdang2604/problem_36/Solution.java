package com.nhatdang2604.problem_36;

import java.util.Arrays;

public class Solution {
    public boolean isValidSudoku(char[][] board) {
        if (!checkAllRows(board)) {
            return false;
        }

        if (!checkAllCols(board)) {
            return false;
        }

        if (!checkAllSubBoxes(board)) {
            return false;
        }

        return true;
    }

    private boolean checkAllRows(char[][] board) {
        for (int i = 0; i < 9; ++i) {
            boolean[] checksByDigit = new boolean[10];
            Arrays.fill(checksByDigit, false);
            for (int j = 0; j < 9; ++j) {
                char cell = board[i][j];
                if (cell == '.') {
                    continue;
                }

                int cellAsDigit = (int)cell - (int)'0';
                if (checksByDigit[cellAsDigit]) {
                    return false;
                }

                checksByDigit[cellAsDigit] = true;
            }
        }

        return true;
    }

    private boolean checkAllCols(char[][] board) {
        for (int i = 0; i < 9; ++i) {
            boolean[] checksByDigit = new boolean[10];
            Arrays.fill(checksByDigit, false);
            for (int j = 0; j < 9; ++j) {
                char cell = board[j][i];
                if (cell == '.') {
                    continue;
                }

                int cellAsDigit = (int)cell - (int)'0';
                if (checksByDigit[cellAsDigit]) {
                    return false;
                }

                checksByDigit[cellAsDigit] = true;
            }
        }

        return true;
    }

    private boolean checkAllSubBoxes(char[][] board) {
        int[] offsets = new int[]{0, 3, 6};
        for (int startRowOffset: offsets) {
            for (int startColOffset: offsets) {
                if (!checkSubBox(board, startRowOffset, startColOffset)) {
                    return false;
                }
            }
        }

        return true;
    }

    private boolean checkSubBox(char[][] board, int startRowOffset, int startColOffset) {
        boolean[] checksByDigit = new boolean[10];
        Arrays.fill(checksByDigit, false);
        for (int i = startRowOffset; i < startRowOffset + 3; ++i) {
            for (int j = startColOffset; j < startColOffset + 3; ++j) {
                char cell = board[j][i];
                if (cell == '.') {
                    continue;
                }

                int cellAsDigit = (int)cell - (int)'0';
                if (checksByDigit[cellAsDigit]) {
                    return false;
                }

                checksByDigit[cellAsDigit] = true;
            }
        }

        return true;
    }
}
 