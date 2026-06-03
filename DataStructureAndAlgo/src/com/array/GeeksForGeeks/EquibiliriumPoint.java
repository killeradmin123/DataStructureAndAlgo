package com.array.GeeksForGeeks;
//Given an array arr of non-negative numbers. The task is to find the first equilibrium point in an array.
//        The equilibrium point in an array is an index (or position) such that the sum of all elements
//        before that index is the same as the sum of elements after it.
//        Note: Return equilibrium point in 1-based indexing. Return -1 if no such point exists.


public class EquibiliriumPoint {
    public static void main(String[] args) {
        int[] a={1, 3, 5, 2, 2};
        System.out.println(equilibriumPoint(a));
    }
    private static int equilibriumPoint(int[] a) {
        int totalSum=0;
        for(int i=0;i<a.length;i++){
            totalSum+=a[i];
        }
        int sum=0;
        for(int i=0;i<a.length;i++){
            totalSum-=a[i];
            if(totalSum == sum)
                return i+1;
            sum+=a[i];
        }
        return -1;
    }

}
