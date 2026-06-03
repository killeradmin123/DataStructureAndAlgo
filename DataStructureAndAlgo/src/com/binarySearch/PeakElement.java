package com.binarySearch;
//https://leetcode.com/problems/find-peak-element/description/
//A peak element is an element that is strictly greater than its neighbors.
public class PeakElement {
    public static void main(String[] args) {
        int[] nums={6,2,1};
        //return the index of the peak element
        System.out.println(peakElement(nums));
    }

    private static int peakElement(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {

            int mid = left + (right - left) / 2;
            System.out.println("mid->"+mid+" left->"+left+" right->"+right);
            if (nums[mid] > nums[mid + 1]) {
                // descending slope → peak is left
                right = mid;
            } else {
                // ascending slope → peak is right
                left = mid + 1;
            }
        }
        return left;   // or right (both same)
    }
}
