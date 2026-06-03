package com.array.GeeksForGeeks;

public class CountPair {
    public static void main(String[] args) {
        int[] a={1, 2, 3, 4, 5, 6, 7};
        int k=8;
        System.out.println("No of pair count->  "+countPair(a,k));
    }

    private static int countPair(int[] a, int k) {
        int count=0;
        int start=0,end=a.length-1;

        while(start<end){
            int sum=a[start]+a[end];
            if(sum == k){
                count++;
                start++;
                end--;
            } else if(sum<k){
                start++;
            } else {
                end--;
            }
        }
        return count;
    }
}
