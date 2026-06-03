package com.array.GeeksForGeeks;

import java.util.ArrayList;

public class MaxOfSubarray {
    public static void main(String[] args) {
        int[] a={1,2,3,1,4,5,2,3,6};
        ArrayList<Integer> res=max_of_subarrays(a,3);
        for(int num:res)
            System.out.print(num+" ");
    }
    public static ArrayList<Integer> max_of_subarrays(int arr[], int k) {
        ArrayList<Integer> res=new ArrayList<>();

        int slow=0;
        int fast=k-1;

        while(fast<arr.length){
            int max=0;
            for(int i=slow;i<=fast;i++){
                max=Math.max(max,arr[slow]);
            }
            res.add(max);
            fast++;
            slow++;
        }
        return res;
    }
}
