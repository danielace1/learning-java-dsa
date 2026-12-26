package com.example.problems.leetcode.linked_list;

import java.util.PriorityQueue;
import java.util.Queue;

public class Problem23 {
    class Solution {
        public ListNode mergeKLists(ListNode[] lists) {

            Queue<ListNode> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));

            for (int i = 0; i < lists.length; i++) {
                if (lists[i] != null) {
                    pq.add(lists[i]);
                }
            }

            ListNode dummy = new ListNode(0);
            ListNode curr = dummy;

            while (!pq.isEmpty()) {
                ListNode temp = pq.poll();
                curr.next = temp;
                curr = curr.next;

                if (temp.next != null) {
                    pq.add(temp.next);
                }
            }

            return dummy.next;
        }
    }
}

class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}