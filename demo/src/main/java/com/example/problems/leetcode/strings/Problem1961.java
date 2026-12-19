package com.example.problems.leetcode.strings;


// https://leetcode.com/problems/check-if-string-is-a-prefix-of-array
public class Problem1961 {
    class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String res="";

        for(int i=0;i<words.length;i++){
            res+=words[i];

            if(res.equals(s)){
                return true;
            }


            if(res.length()>s.length()){
                return false;
            }
        }

        return false;
    }
}
}