package com.array.leetcode;

public class NiceSubArray {
    public static void main(String[] args) {
        int[] a= {2,2,2,1,2,2,1,2,2,2};
        int k=2;
        System.out.println("Number of SubArray->" + subArray(a,k));
    }

    private  static int subArray(int[] a,int k){

        return noOfSubArray(a,k)-noOfSubArray(a,k-1);
    }
    private static int noOfSubArray(int[] a, int k) {
        int l=0,r=0,count=0,sum=0;
        while(r<a.length){
            sum+=a[r]%2;
            while(sum>k){
                sum-=a[l]%2;
                l++;
            }
            count  = count + (r-l+1);
            r++;
        }
        return count;
    }
}
