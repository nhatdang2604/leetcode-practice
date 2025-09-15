package com.nhatdang2604.problem_23;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();
        ListNode result = solution.mergeKLists(new ListNode[] {null});

        System.out.println(result.val);
    }
}