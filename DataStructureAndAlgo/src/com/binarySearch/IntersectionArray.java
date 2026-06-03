package com.binarySearch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//https://leetcode.com/problems/intersection-of-two-arrays/?envType=problem-list-v2&envId=binary-search
public class IntersectionArray {
    public static void main(String[] args) {
        int[] a1={1,2,3,1};
        int[] a2={2,3};
        int[] result = intersection(a1,a2);
        System.out.println(Arrays.toString(result));
    }

    private static int[] intersection(int[] a1, int[] a2) {
        Arrays.sort(a1);
        Arrays.sort(a2);
        List<Integer> list=new ArrayList<>();

        for(int i=0;i<a1.length;i++){
            if(i > 0 && a1[i] == a1[i - 1]){
                continue;
            }
            if(binarySearch(a1[i], a2)){
                list.add(a1[i]);
            }
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
    private static boolean binarySearch(int target,int[] arr){
        int low=0;
        int high=arr.length-1;

        while(low<=high){
            int mid = low+(high-low)/2;
            if(arr[mid]==target){
                return true;
            } else if(arr[mid] < target){
                low = mid+1;
            } else{
                high = mid-1;
            }
        }
        return false;
    }
}
