package com.example.problems.leetcode.strings;

import java.util.ArrayList;
import java.util.List;

public class Problem1796 {
    class Solution {
        public int secondHighest(String s) {
            List<Integer> arr = new ArrayList<>();

            int largest = -1;
            int secondL = -1;

            for (char ch : s.toCharArray()) {
                if (Character.isDigit(ch)) {
                    int num = ch - '0';

                    if (num > largest) {
                        secondL = largest;
                        largest = num;
                    } else if (num > secondL && num != largest) {
                        secondL = num;
                    }

                }
            }

            return secondL;

        }
    }
}
