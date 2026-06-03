package com.array.GeeksForGeeks;

import java.util.HashMap;

public class TotalFruits {
    public static void main(String[] args) {
        int[] a={3, 1, 2, 2, 2, 2};
        System.out.println(totalFruits(a));
    }

    private static int totalFruits(int[] a) {
        int l=0,r=0,maxLen=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        while(r<a.length){
            map.put(a[r],map.getOrDefault(a[r],0)+1);
            if(map.size()>2){
                map.put(a[l],map.get(a[l])-1);
                if(map.get(a[l])==0)
                    map.remove(a[l]);
                l++;
            }
            maxLen=Math.max(maxLen,r-l+1);
            r++;
        }
        return maxLen;
    }
}
