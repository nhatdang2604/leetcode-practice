package com.nhatdang2604.problem_794;

public class Solver {
    private int xCount = 0;
    private int oCount = 0;
    private int xWinCount = 0;
    private int oWinCount = 0;

    public boolean validTicTacToe(String[] board) {
        countMark(board);
        if (hasImpossibleCount()) {
            return false;
        }

        countWins(board);
        if (hasImpossibleWins()) {
            return false;
        }

        return true;
    }

    private void countMark(String[] board) {
        for (String row: board) {
            for (int i = 0; i < row.length(); ++i) {
                char cell = row.charAt(i);
                this.xCount = ('X' == cell) ? this.xCount + 1: this.xCount;
                this.oCount = ('O' == cell) ? this.oCount + 1: this.oCount;
            }
        }
    }

    private boolean hasImpossibleCount() {
        return (this.xCount != (this.oCount + 1)) && (this.xCount != this.oCount);
    }

    private void countWins(String[] board) {
        for (int row = 0; row < board.length; ++row) {
            for (int col = 0; col < board[row].length(); ++col) {
                if (isWin(board, row, col, 'O')) {
                    this.oWinCount++;
                }

                if (isWin(board, row, col, 'X')) {
                    this.xWinCount++;
                }
            }
        }
    }

    private boolean hasImpossibleWins() {
        boolean areBothWin = this.xWinCount > 0 && this.oWinCount > 0;
        boolean xWinButBothHaveSameCount = this.xWinCount > 0 && (this.xCount == this.oCount);
        boolean oWinButhXCountLarger = this.oWinCount > 0 && (this.xCount > this.oCount);

        return areBothWin || xWinButBothHaveSameCount || oWinButhXCountLarger;
    }

    private boolean isWin(String[] board, int row, int col, char mark) {
        boolean isWinByCol, isWinByRow, isWinByDiagonal; 
        isWinByCol = isWinByRow = isWinByDiagonal = false;

        try {
            char cell1 = board[row].charAt(col);
            char cell2 = board[row + 1].charAt(col);
            char cell3 = board[row + 2].charAt(col);
            isWinByCol = ((cell1 == cell2) && (cell2 == cell3) && (cell3 == mark));
        } catch (Exception ignored) {}

        try {
            char cell1 = board[row].charAt(col);
            char cell2 = board[row].charAt(col + 1);
            char cell3 = board[row].charAt(col + 2);
            isWinByRow = ((cell1 == cell2) && (cell2 == cell3) && (cell3 == mark));
        } catch (Exception ignored) {}

        try {
            char cell1 = board[row].charAt(col);
            char cell2 = board[row + 1].charAt(col + 1);
            char cell3 = board[row + 2].charAt(col + 2);
            isWinByDiagonal = ((cell1 == cell2) && (cell2 == cell3) && (cell3 == mark));
        } catch (Exception ignored) {}

        try {
            char cell1 = board[row].charAt(col);
            char cell2 = board[row + 1].charAt(col - 1);
            char cell3 = board[row + 2].charAt(col - 2);
            isWinByDiagonal = ((cell1 == cell2) && (cell2 == cell3) && (cell3 == mark));
        } catch (Exception ignored) {}

        return isWinByCol || isWinByRow || isWinByDiagonal;
    }
}
 