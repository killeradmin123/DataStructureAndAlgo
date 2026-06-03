package com.array.leetcode;

import java.util.Arrays;

public class MaxMeetings {
    public static void main(String[] args) {
        int[] start = {10, 1, 7, 3, 2};
        int[] end   = {20, 2, 8, 4, 3};

        System.out.println(maxMeetings(start, end)); // Output: 4
    }

    private static int maxMeetings(int[] start, int[] end) {
        Integer[] idx = new Integer[end.length];
        for (int i = 0; i < end.length; i++) idx[i] = i;
        for (Integer integer : idx) {
            System.out.print(integer + " ");
        }
        System.out.println();
        Arrays.sort(idx, (i, j) -> end[i] - end[j]);
        for (Integer integer : idx) {
            System.out.print(integer + " ");
        }
        System.out.println();

        int count = 0, lastEnd = -1;

        for (int i : idx) {
            if (start[i] > lastEnd) {
                count++;
                lastEnd = end[i];
            }
        }
        return count;
    }
}
