package com.Stack;

import java.util.ArrayList;
import java.util.List;

//Given an array of N integers and Q queries of indices.
// Return a list NGEs[] where NGEs[i] stores the count of elements strictly
//greater than the current element (arr[indices[i]]) to the right of indices[i].
public class CountNGEs {
    public static void main(String[] args) {
        int[] nums = { 3, 4, 2, 7, 5, 8, 10, 6 };
        int queries = 2;
        int[] indices = { 0, 5 };
        // Function call
        nextGreaterElements(nums.length, nums, queries, indices);
    }
    static class Pair<k,v>{
        k first;
        v second;
        Pair(k first,v second){
            this.first=first;
            this.second=second;
        }
    }

    private static void nextGreaterElements(int n, int[] nums, int queries, int[] indices) {
        List<Pair<Integer,Integer>> vec=new ArrayList<>();
        for(int i=0;i<n;i++){
            vec.add(new Pair<>(nums[i],i));
        }
        int[] ans=new int[n];
        mergeSort(vec,ans,0,n-1);

        for(int i=0;i<indices.length;i++){
            int j=indices[i];
            System.out.print(ans[j]+" ");
        }
    }

    private static void mergeSort(List<Pair<Integer, Integer>> vec, int[] ans, int low, int high) {
        int mid;
        if(low<high){
            mid=low + (high-low)/2;
            mergeSort(vec,ans,low,mid);
            mergeSort(vec,ans,mid+1,high);
            merge(vec,ans,low,mid,high);
        }
    }

    private static void merge(List<Pair<Integer, Integer>> vec, int[] ans, int low, int mid, int high) {
        int n1 = mid - low + 1;
        int n2 = high - mid;
        ArrayList<Pair<Integer, Integer>> arr = new ArrayList<>();
        ArrayList<Pair<Integer, Integer>> brr = new ArrayList<>();
        for (int i = 0; i < n1; i++) {
            arr.add(vec.get(i + low));
        }
        for (int i = 0; i < n2; i++) {
            brr.add(vec.get(i + mid + 1));
        }
        int i = 0;
        int j = 0;
        int k = low;
        while (i < n1 && j < n2) {
            if (arr.get(i).first < brr.get(j).first) {
                // Finding number of next greater elements
                ans[arr.get(i).second] += n2 - j;
                vec.set(k, arr.get(i));
                i++;
                k++;
            } else {
                vec.set(k, brr.get(j));
                j++;
                k++;
            }
        }
        while (i < n1) {
            vec.set(k, arr.get(i));
            i++;
            k++;
        }
        while (j < n2) {
            vec.set(k, brr.get(j));
            j++;
            k++;
        }
    }
}
