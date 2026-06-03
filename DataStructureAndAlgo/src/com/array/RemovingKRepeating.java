package com.array;

import java.util.HashMap;
import java.util.Map;

/*
You have an array of integers A. Keep removing K repeating (not necessarily consecutive) elements from the array. If at end, array becomes empty return true else false. Examples-
A = {8,8,1,5,5,5,1,1,8}, K = 3, Output = true
A = {8, 1, 5, 5, 1, 5, 8}, K = 3, Output = false
 */
public class RemovingKRepeating {
    public static void main(String[] args) {
        int[] nums={8,8,1,5,5,5,1,1,8};
        int k=3;
        System.out.println(removeKRepeating(nums,k));
    }

    private static boolean removeKRepeating(int[] nums,int k) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            if(map.containsKey(num)){
                map.put(num,map.getOrDefault(num,0)+1);
            } else{
                map.put(num,1);
            }
        }
        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            if(entry.getValue()!=k){
                return false;
            }
        }
        return true;
    }
}
