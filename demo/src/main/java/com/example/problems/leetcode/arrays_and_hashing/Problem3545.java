package com.example.problems.leetcode.arrays_and_hashing;

import java.util.Arrays;

// https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters
public class Problem3545 {
    class Solution {
        public int minDeletion(String s, int k) {
            int[] freq = new int[26];

            for (char ch : s.toCharArray()) {
                freq[ch - 'a']++;
            }

            int distinct = 0;

            for (int f : freq) {
                if (f > 0) {
                    distinct++;
                }
            }

            if (distinct <= k) {
                return 0;
            }

            Arrays.sort(freq);

            int del = 0;

            for (int f : freq) {
                if (f > 0 && distinct > k) {
                    del += f;
                    distinct--;
                }
            }

            return del;
        }
    }
}
