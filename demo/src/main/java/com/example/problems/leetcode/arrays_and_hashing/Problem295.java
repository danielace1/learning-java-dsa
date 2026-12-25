package com.example.problems.leetcode.arrays_and_hashing;

import java.util.PriorityQueue;
import java.util.Queue;

// https://leetcode.com/problems/find-median-from-data-stream

public class Problem295 {
    class MedianFinder {
        Queue<Integer> leftPartMaxHeap;
        Queue<Integer> rightPartMinHeap;

        public MedianFinder() {
            leftPartMaxHeap = new PriorityQueue<>((n1, n2) -> n2 - n1);
            rightPartMinHeap = new PriorityQueue<>((n1, n2) -> n1 - n2);
        }

        public void addNum(int num) {
            leftPartMaxHeap.add(num);
            rightPartMinHeap.add(leftPartMaxHeap.poll());

            if (leftPartMaxHeap.size() < rightPartMinHeap.size()) {
                leftPartMaxHeap.add(rightPartMinHeap.poll());
            }
        }

        public double findMedian() {
            if (leftPartMaxHeap.size() > rightPartMinHeap.size()) {
                return leftPartMaxHeap.peek();
            }

            return (leftPartMaxHeap.peek() + rightPartMinHeap.peek()) / 2.0;
        }
    }

    /**
     * Your MedianFinder object will be instantiated and called as such:
     * MedianFinder obj = new MedianFinder();
     * obj.addNum(num);
     * double param_2 = obj.findMedian();
     */
}
