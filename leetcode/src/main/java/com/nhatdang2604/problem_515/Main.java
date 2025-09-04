package com.nhatdang2604.problem_515;

public class Main {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(
            1,
            new TreeNode(
                3,
                new TreeNode(5),
                new TreeNode(3)
            ),
            new TreeNode(
                2,
                null,
                new TreeNode(9)
            )
        );

        Solution solution = new Solution();
        System.out.println(solution.largestValues(root));

        root = new TreeNode(
            1,
            new TreeNode(2),
            new TreeNode(3)
        );

        solution = new Solution();
        System.out.println(solution.largestValues(root));
    }
}