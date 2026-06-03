package com.practice;

import java.util.HashMap;
import java.util.Map;

public class Practice {
    public static void main(String[] args) {
        try{
            int div= div(4,0);
            System.out.println("Div->"+div);
        } catch (ArithmeticException e){
            System.out.println("Exception occured in called method");
            System.out.println(div(4,2));
        }

       int add=add(4,6);
        System.out.println("Add value->"+add);
    }

    public static int div(int a,int b){
        System.out.println("a->"+a+" b->"+b);
        if(b==0){
            System.out.println("given value is 0");
            throw new ArithmeticException();
        }
        return a/b;
    }
    public static int add(int a,int b){
        return a+b;
    }
}
