package com.nhatdang2604.problem_23;

import java.util.PriorityQueue;

public class Solution {
    public ListNode mergeKLists(ListNode[] lists) {

        PriorityQueue<ListNode> minHeap = new PriorityQueue<>((x, y) -> Integer.compare(x.val, y.val) );
        for (ListNode head: lists) {
            if (head != null) {
                minHeap.add(head);
            }
        }

        ListNode head = new ListNode();
        ListNode iterator = head; // init with dummy
        while (!minHeap.isEmpty()) {
            ListNode temp = minHeap.poll();
            ListNode newHead = temp.next;
            if (newHead != null) {
                minHeap.add(newHead);
            }
            iterator.next = temp;
            iterator = temp;
        }
    
        return head.next;
    }    
}