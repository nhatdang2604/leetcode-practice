package com.nhatdang2604.problem_347;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Solution {

    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqByNum = new HashMap<>();
        for (int num: nums) {
            int freq = freqByNum.getOrDefault(num, 0) + 1;
            freqByNum.put(num, freq);
        }

        List<List<Integer>> freqBuckets = new ArrayList<>(nums.length + 1);
        for (int i = 0; i <= nums.length; ++i) {
            freqBuckets.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> entry: freqByNum.entrySet()) {
            Integer num = entry.getKey();
            Integer freq = entry.getValue();
            
            List<Integer> bucket = freqBuckets.get(freq);
            bucket.add(num);
            freqBuckets.set(freq, bucket);
        }

        int[] res = new int[k];
        int count = 0;
        for (int i = freqBuckets.size() - 1; i >= 0; --i) {
            List<Integer> bucket = freqBuckets.get(i);
            for (int item: bucket) {                
                res[count] = item;
                count++;

                if (count == k) {
                    return res;
                }
            }
        }
        
        return res;
    }

    /**
     * Already AC with this approach
     * @param nums
     * @param k
     * @return
     */
    public int[] topKFrequentWithHeapApproach(int[] nums, int k) {
    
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