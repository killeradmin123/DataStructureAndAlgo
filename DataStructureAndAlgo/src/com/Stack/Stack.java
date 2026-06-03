package com.Stack;

public class Stack {
    int top;
    int[] arr;
    public Stack(){
        arr=new int[1000];
        top=-1;
    }
    public void printStack(){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
            if(top==i){
                break;
            }
        }
        System.out.println();
    }
    public void push(int x){
        arr[++top]=x;
    }

    public int pop() throws Exception {
        if(top==-1)
            throw new Exception("Stack is Empty, add numbers into the stack before popping it.");
        return arr[top--];
    }
}
