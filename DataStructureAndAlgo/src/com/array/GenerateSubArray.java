package com.array;

import java.util.ArrayList;
import java.util.List;

public class GenerateSubArray {

	public static void main(String[] args) {
		 int[] arr = {1, 2, 3, 1,1,1,1};
	        List<List<Integer>> subarrays = generateSubarrays(arr);

	        // Print the generated subarrays
	        for (List<Integer> subarray : subarrays) {
	            System.out.println(subarray);
	        }
	    }

	    private static List<List<Integer>> generateSubarrays(int[] arr) {
	        List<List<Integer>> result = new ArrayList<>();

	        int n = arr.length;

	        // Generate subarrays using a sliding window
	        for (int start = 0; start < n; start++) {
	            List<Integer> currentSubarray = new ArrayList<>();
	           // int sum = 0;

	            for (int end = start; end < n; end++) {
	               // sum += arr[end];
	                currentSubarray.add(arr[end]);
	                result.add(new ArrayList<>(currentSubarray));
	            }
	        }

	        return result;

	}

}
