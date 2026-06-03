package com.PrefixSum;

import java.util.HashMap;
import java.util.Map;

//https://leetcode.com/problems/subarray-sum-equals-k/
public class SubarraySum {
    public static void main(String[] args) {
        int[] num={3};
        int k=3;
        System.out.println(subarraySum(num,k));
    }

    private static int subarraySum(int[] num, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int prefixSum=0;
        int count=0;
        for(int x:num){
            prefixSum+=x;
            if(map.containsKey(prefixSum-k)){
                count+=map.get(prefixSum-k);
            }
            map.put(prefixSum,map.getOrDefault(prefixSum,0)+1);
        }
        return count;
    }
}
