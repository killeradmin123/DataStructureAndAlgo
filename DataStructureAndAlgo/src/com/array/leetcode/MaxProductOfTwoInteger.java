package com.array.leetcode;

public class MaxProductOfTwoInteger {
    public static void main(String[] args) {
        int[] a ={7, 17, 13, 19, 5};
        System.out.println(maxProduct(a));
    }

    private static int maxProduct(int[] a) {
        if(a.length<2)
            throw new IllegalArgumentException("Array must contains atleast two numbers");
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        int min1=Integer.MAX_VALUE;
        int min2=Integer.MAX_VALUE;

        for(int num:a){
            //update max values
            if(num>max1){
                max2 = max1;
                max1=num;
            } else if(num > max2){
                max2 = num;
            }

            //update min values
            if(num<min1){
                min2= min1;
                min1=num;
            } else if(num<min2){
                min2=num;
            }
        }
        return Math.max(max1*max2,min1*min2);
    }
}
