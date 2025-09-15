package com.nhatdang2604.problem_146;

import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class LRUCache {

    private final int capacity;
    private final Deque<Integer> queue;
    private final Map<Integer, Integer> kvMap;
    private final Map<Integer, Integer> freqByKey;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        queue = new LinkedList<>();
        kvMap = new HashMap<>();
        freqByKey = new HashMap<>();
    }
    
    public int get(int key) {
        int value = kvMap.getOrDefault(key, -1);
        if (value == -1) {
            return value;
        }
        pushKeyToQueue(key);

        return value;
    }

    private void pushKeyToQueue(int key) {
        int freq = freqByKey.getOrDefault(key, 0);
        freqByKey.put(key, freq + 1);
        queue.addFirst(key);
    }
    
    public void put(int key, int value) {
        if (kvMap.containsKey(key)) {
            pushKeyToQueue(key);
            kvMap.put(key, value);
            return;
        }

        if (kvMap.size() == capacity) {
            evict();
        }
        pushKeyToQueue(key);
        kvMap.put(key, value);
    }

    private void evict() {
        while (true) {
            int tail = queue.pollLast();
            int freq = freqByKey.get(tail) - 1;
            freqByKey.put(tail, freq);
            if (freq == 0) {
                kvMap.remove(tail);
                break;
            }
        }
    
    }
}
