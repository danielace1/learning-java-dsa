package com.example.problems.leetcode.arrays_and_hashing;

// https://leetcode.com/problems/insert-interval/
public class Problem57 {
    class Solution {
        public int[][] insert(int[][] intervals, int[] newInterval) {
            int s = intervals.length;

            int[][] temp = new int[s + 1][2];

            int i = 0;
            int j = 0;

            while (i < s && intervals[i][1] < newInterval[0]) {
                temp[j] = intervals[i];
                i++;
                j++;
            }

            while (i < s && intervals[i][0] <= newInterval[1]) {
                newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
                newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
                i++;
            }

            temp[j] = newInterval;
            j++;

            while (i < s) {
                temp[j] = intervals[i];
                i++;
                j++;
            }

            int[][] res = new int[j][2];

            for (int k = 0; k < j; k++) {
                res[k] = temp[k];
            }

            return res;
        }
    }
}
