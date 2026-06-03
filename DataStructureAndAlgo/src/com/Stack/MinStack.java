package com.Stack;

import java.util.Stack;

//Design minStack that should give the min value in O(1) time complexity.
public class MinStack {
    int minEle;
    Stack<Integer> s;

    public MinStack(){
        minEle=Integer.MAX_VALUE;
        s=new Stack<>();
    }

    public int getMin(){
        if(s.isEmpty()){
            return -1;
        }
        return minEle;
    }
    public int pop(){
        if(s.isEmpty()){
            return -1;
        }
        int top=s.pop();
        if(top<minEle){
            int originalMinEle=minEle;
            minEle=2*minEle - top;
            return originalMinEle;
        } else
            return top;
    }

    public void push(int x){
        if(s.isEmpty()){
            minEle=x;
            s.push(x);
        } else if (x<minEle) {
            s.push(2 * x - minEle);
            minEle = x;
        }else {
            s.push(x);
        }
    }
}
