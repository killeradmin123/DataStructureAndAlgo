package com.Stack;
import java.util.*;
import java.util.Stack;

public class DeleteMid {
    public static Stack deleteMid(Stack<Integer> s, int sizeOfStack) {
        java.util.Stack<Integer> temp=new java.util.Stack<>();
        int mid;
        if(sizeOfStack%2==0){
            mid = (sizeOfStack/2);
        } else
            mid= (sizeOfStack/2)+1;

        while(sizeOfStack!=mid){
            temp.push(s.peek());
            s.pop();
            sizeOfStack--;
        }

        s.pop();
        while(!temp.isEmpty()){
            s.push(temp.peek());
            temp.pop();
        }
        return s;
    }
}
