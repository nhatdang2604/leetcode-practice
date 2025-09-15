package com.nhatdang2604.problem_347;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Solution {
    public int[] topKFrequent(int[] nums, int k) {
    
        Map<Integer, Integer> freqByNum = new HashMap<>();
        for (int num: nums) {
            int freq = freqByNum.getOrDefault(num, 0) + 1;
            freqByNum.put(num, freq);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> maxHeap = new PriorityQueue<>((x, y) -> y.getValue() - x.getValue());
        for (Map.Entry<Integer, Integer> entry: freqByNum.entrySet()) {
            maxHeap.add(entry);
        }

        int[] res = new int[k];
        for (int i = 0; i < k; ++i) {
            Map.Entry<Integer, Integer> top = maxHeap.poll();
            res[i] = top.getKey();
        }
        
        return res;
    }
}