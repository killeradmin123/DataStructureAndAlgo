package com.customQueue;

public class CustomQueue {
    private int[] arr;
    private  int start;
    private int end;
    private int factor;
    private int capacity;

    public CustomQueue(int capacity){
        this.capacity=capacity;
        arr=new int[capacity];
        start=0;
        end = 0;
        factor=0;
    }
    public boolean push(int val){
        arr[end]=val;
        end++;
        return true;
    }
    public int pop(){
        if(arr.length == 0){
            throw new RuntimeException("Queue is empty");
        }
        return arr[start++];
    }
    public int seek(int index){
        if(start+index<0 && start+index>arr.length){
            throw new RuntimeException("Index is out of bound");
        }
        return arr[start+index];
    }
    public void print(){
        for(int arr:arr){
            System.out.print(arr+" ");
        }
    }

    public static void main(String[] args) {
        CustomQueue queue=new CustomQueue(5);
        queue.push(5);
        queue.push(6);
        queue.push(10);
        queue.push(12);
        queue.push(1);
        System.out.println(queue.seek(3));
        System.out.println(queue.pop());
        queue.push(15);
        queue.print();
    }
}
