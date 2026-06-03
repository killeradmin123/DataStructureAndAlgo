package com.array.GeeksForGeeks;

import java.util.ArrayList;
import java.util.List;

public class SubArraySum {
    public static void main(String[] args) {
        int[] a={1,2,3,7,5};
        int k=12;
        ArrayList<Integer> res=subArraySum(a,k);
        for(int val:res)
            System.out.print(val+" ");
    }

    private static ArrayList<Integer> subArraySum(int[] a, int k) {
        ArrayList<Integer> res=new ArrayList<>();

        for(int i=0;i<a.length;i++){
            int sum=0;
            for(int j=i;j<a.length;j++){
                sum+=a[j];
                if(sum == k){
                    res.add(i+1);
                    res.add(j+1);
                    break;
                }
            }
            if(sum == k)
                break;
        }
        return res.isEmpty()? (ArrayList<Integer>) List.of(-1) :res;
    }
}
