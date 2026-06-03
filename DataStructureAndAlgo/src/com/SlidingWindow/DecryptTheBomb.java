package com.SlidingWindow;

import java.util.Arrays;

//https://leetcode.com/problems/defuse-the-bomb/description/
//BruteForce and TC:O(n*k)
public class DecryptTheBomb {
    public static int[] decrypt(int[] a,int k){
        int[] defuse=new int[a.length];
        if(k==0){
            return defuse;
        }
        for(int i=0;i<a.length;i++){
            if(k>0){
                for(int j=i+1;j<i+1+k;j++){
                    defuse[i]+=a[j%a.length];
                }
            } else {
                for(int x=i-Math.abs(k);x<i;x++){
                    defuse[i]+=a[(x+a.length)%a.length];
                }
            }
        }

        return defuse;
    }

    //Optimized:sliding window
    public static int[] decryptV1(int[] a, int k){
        int n=a.length;
        int[] defuse =new int[n];

        if(k == 0){
            return defuse;
        }

        int start=1,end=k,sum=0;
        if(k<0){
            start = n-Math.abs(k);
            end = n-1;
        }
        for(int i=start;i<=end;i++){
            sum+=a[i];
        }

        for(int i=0;i<n;i++){
            defuse[i]=sum;

            sum -= a[start%n];
            sum += a[(end+1)%n];

            start++;
            end++;
        }
        return defuse;
    }
    public static void main(String[] args) {
        int[] a ={5,7,1,4};
        int k=3;
        int[] result=decryptV1(a,k);
        Arrays.stream(result)
                .forEach(n-> {
                    System.out.print(n + " ");
                });
    }
}
