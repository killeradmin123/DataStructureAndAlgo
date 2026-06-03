package com.Stack;

import java.util.Arrays;
import java.util.Stack;

//Given a circular integer array nums (i.e., the next element of nums[nums.length - 1] is nums[0]),
//        return the next greater number for every element in nums.
//https://leetcode.com/problems/next-greater-element-ii/description/
public class NextGreaterElement2 {
    public static void main(String[] args) {
        int[] a={1,2,1};
        int[] res=nextGreaterElement2(a);
        Arrays.stream(res).forEach(item-> System.out.print(item+" "));
    }

    private static int[] nextGreaterElement2(int[] a) {
        int n=a.length;
        int[] res=new int[n];
        Stack<Integer>stack=new Stack<>();

        for(int i=2*n-1;i>=0;i--){
            while(!stack.isEmpty() && a[i%n] >= stack.peek()){
                stack.pop();
            }
            if(i<n){
                res[i]=stack.isEmpty()?-1:stack.peek();
            }
            stack.push(a[i%n]);
        }
        return res;
    }
}
