package com.nhatdang2604.problem_118;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < numRows; ++i) {
            List<Integer> currentRow = new ArrayList<>();
            for (int j = 0; j < i + 1; ++j) {
                if (j == 0 || j == i) {
                    currentRow.add(1);
                    continue;
                }

                List<Integer> prevRow = res.get(i - 1);
                int value = prevRow.get(j - 1) + prevRow.get(j);
                currentRow.add(value);
            }
            res.add(currentRow);
        }

        return res;
    }
}