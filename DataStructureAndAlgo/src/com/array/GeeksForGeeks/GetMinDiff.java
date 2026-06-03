package com.array.GeeksForGeeks;
//Given a positive integer k and an array arr[] denoting heights of towers,
//        you have to modify the height of each tower either by increasing or decreasing them by k only once.
//        Find out what could be the possible minimum difference of the height
//        of shortest and longest towers after you have modified each tower.
//https://www.geeksforgeeks.org/problems/minimize-the-heights-i/1

import java.util.Arrays;

public class GetMinDiff {
    public static void main(String[] args) {
        int[] a={3,6,9,5,2,1};
        int k=2;
        getMinDiff(k,a);
    }

    private static void getMinDiff(int k, int[] a) {
        Arrays.sort(a);
        int n=a.length;
        int ans=a[n-1]-a[0];

        for(int i=1;i<n;i++){
            int min = Math.min(a[0]+k,a[i]-k);
            int max= Math.max(a[i-1]+k,a[n-1]-k);
            ans=Math.max(ans,max-min);
        }
        System.out.println(ans);
    }
}
