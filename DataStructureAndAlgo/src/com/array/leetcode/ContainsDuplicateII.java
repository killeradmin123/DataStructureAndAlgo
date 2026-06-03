package com.array.leetcode;

import java.util.HashSet;

//https://leetcode.com/problems/contains-duplicate-ii/?envType=problem-list-v2&envId=sliding-window
public class ContainsDuplicateII {
    public static void main(String[] args) {
        int[] a={0,1,2,3,2,5};
        int k=3;
        System.out.println(containsNearbyDuplicate(a,k));
        System.out.println(containsNearbyDuplicateV1(a,k));
    }

    //brute force approach
    private static boolean containsNearbyDuplicate(int[] a, int k) {
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[i]==a[j] && Math.abs(i-j)<=k){
                    return true;
                }
            }
        }
        return false;
    }

    //Optimize solution
    //Used Hashset of window k, if window become greater than k remove from i-k;
    // and keep check for duplicate if found return true
    private static boolean containsNearbyDuplicateV1(int[] a, int k) {
        HashSet<Integer> window=new HashSet<>();

        for(int i=0;i<a.length;i++){
            if(window.contains(a[i])){
                return true;
            }
            window.add(a[i]);
            if(window.size()>k){
                window.remove(a[i-k]);
            }
        }
        return false;
    }
}
