package com.array.leetcode;

import java.util.HashMap;

public class SearchInsert {
    public static void main(String[] args) {
        int[] a={1,3,5,6};
        int target= 2;
        int result = searchInsert(a,target);
        System.out.println(result);

    }
    private static int searchInsert(int[] a, int target) {
        int count=0;
        for(int i=0;i<a.length;i++){
            if(target>a[i]){
                count++;
            }
            if(a[i]==target) {
                return i;
            }
        }
        return count;
    }
}
