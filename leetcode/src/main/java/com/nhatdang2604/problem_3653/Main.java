package com.nhatdang2604.problem_3653;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(
            solution.xorAfterQueries(
                new int[]{780},
                new int[][]{
                    new int[]{0, 0, 1, 13},
                    new int[]{0, 0, 1, 17},
                    new int[]{0, 0, 1, 9},
                    new int[]{0, 0, 1, 18},
                    new int[]{0, 0, 1, 16},
                    new int[]{0, 0, 1, 6},
                    new int[]{0, 0, 1, 4},
                    new int[]{0, 0, 1, 11},
                    new int[]{0, 0, 1, 7},
                    new int[]{0, 0, 1, 18},
                    new int[]{0, 0, 1, 8},
                    new int[]{0, 0, 1, 15},
                    new int[]{0, 0, 1, 12}
                }
            )
        );
    }
}