package com.linkedlist;

public class MultiplyTwoSLL {
    public static long multiplyTwoLists(Node first,Node second){
        long MOD=1000000007;
        long num1=0,num2=0;

        while(first!=null || second!=null){
            if(first!=null){
                num1=((num1*10) + first.data)%MOD;
                first=first.next;
            }

            if(second!=null){
                num2=((num2*10) + second.data)%MOD;
                second=second.next;           }
        }
        return (num1 * num2)% MOD;
    }
}