package com.array;

public class FindFirstMissingPositveNumber {
    private static int firstMissingPositive(int[] a) {
        int shift= segregate(a);

        for(int i=shift;i<a.length;i++){
            int val=Math.abs(a[i]);
            if(val-1+shift<a.length && a[val-1+shift]>0){
                a[val-1+shift]= -a[val-1+shift];
            }
        }
        for(int i=shift;i<a.length;i++) {
            if (a[i] > 0) {
                return i + 1 - shift;
            }
        }
        return a.length+1-shift;
    }

    private static int segregate(int[] a) {
        int j=0;
        for(int i=0;i<a.length;i++){
            if(a[i]<=0){
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;
                j++;
            }
        }
        return j;
    }

    public static void main(String[] args) {
        int a[]={-10,-4,0,1,3};
        System.out.println("Missing number:"+ firstMissingPositive(a));

    }
}


