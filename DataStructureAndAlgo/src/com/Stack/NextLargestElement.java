package com.Stack;

import java.util.ArrayList;
import java.util.Stack;

public class NextLargestElement {
    public static void main(String[] args) {
        int[] a ={4,1,3,5,6,2,7,8};
        for(int x:a)
            System.out.print(x+" ");
        System.out.println();
        ArrayList<Integer> result=nextLargerElementV1(a);
        for(int item:result)
            System.out.print(item+" ");
    }
    //This method might lead to time exceeding
    private static ArrayList<Integer> nextLargerElement(int[] a) {
        int n=a.length;
        ArrayList<Integer> res=new ArrayList<>(n);
        for(int i=0;i<n;i++){
            res.add(-1);
        }
        Stack<Integer> stack=new Stack<>();
        for(int i=a.length-1;i>=0;i--){
            while(!stack.isEmpty() && a[i]>= stack.peek()){
                stack.pop();
            }
            if(!stack.isEmpty()){
                res.set(i,stack.peek());
            }else {
                res.set(i,-1);
            }
            stack.push(a[i]);
        }
        return res;
    }
    public static ArrayList<Integer> nextLargerElementV1(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        ArrayList<Integer> ansList = new ArrayList<>(arr.length);
        for(int i =0; i<arr.length;i++)
            ansList.add(-1);
        for(int i =0; i<arr.length;i++) {
            while(!stack.isEmpty() && arr[i]>arr[stack.peek()] )
            {
                ansList.set(stack.pop(),arr[i]);
            }
            stack.push(i);
        }
        return ansList;
    }
}
