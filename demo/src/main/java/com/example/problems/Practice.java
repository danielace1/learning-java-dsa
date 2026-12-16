package com.example.problems;

import java.util.Arrays;
import java.util.HashMap;

public class Practice {
    public static void main(String[] args) {

        int[] arr = { 1, 0, 2, 0, 5, 6, 8 };

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        System.out.println(map);

    }

}