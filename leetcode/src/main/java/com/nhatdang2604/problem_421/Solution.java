package com.nhatdang2604.problem_421;

public class Solution {
    public int findMaximumXOR(int[] nums) {
        Trie trie = new Trie(nums);      
        int maxXOR = 0;
        for (int num: nums) {
            int inversion = trie.getTheMostInvertOf(num);
            maxXOR = Math.max(maxXOR, num ^ inversion);
        }

        return maxXOR;
    }   
}