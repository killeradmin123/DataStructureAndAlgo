package com.array.leetcode;

import java.util.Arrays;

//https://leetcode.com/problems/boats-to-save-people/description/
public class BoatToSavePeople {
    public static void main(String[] args) {
        int[] people = {3,2,2,1};
        int limit = 3;
        System.out.println(boat(people,limit));
    }

    private static int boat(int[] people, int limit) {
        Arrays.sort(people);
        int left=0,right=people.length-1;
        int boat=0;
        while(left<=right){
            if(people[left]+people[right]>limit){
                right--;
                boat++;
            } else{
                right--;
                left++;
                boat++;
            }
        }
        return boat;
    }

}
