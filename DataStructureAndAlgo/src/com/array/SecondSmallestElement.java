package com.array;

public class SecondSmallestElement {
    public static void main(String[] args) {
        int[] a={3,5,1,4,7};

        System.out.println("Second Smallest element inside the array: "+secondSmallestElement(a));
    }

    private static int secondSmallestElement(int[] a) {
        if(a.length == 2)
            return Math.min(a[0],a[a.length-1]);
        int min=Integer.MAX_VALUE,secondMin=Integer.MAX_VALUE;
        for(int num:a){
            if(num<min){
                secondMin = min;
                min=num;
            } else if(num<secondMin && num!=min){
                secondMin = num;
            }
        }
        return secondMin;
    }

    public static class RemoveDuplicateInSortedArray {

        public static void main(String[] args) {
            int a[]={10,20,46};
            for(int x:a)
                System.out.print(x+" ");
            System.out.println();
            int res[]=removeDuplicate(a);
            for(int i=0;i<res.length-1;i++)
            {
                System.out.print(a[i]+" ");
                if(res[i]==res[i+1])
                    break;
            }
        }

        private static int[] removeDuplicate(int[] a) {
            int res=1;
            for(int i=1;i<a.length;i++)
            {
                if(a[i]!=a[i-1])
                {
                    a[res]=a[i];
                    res++;
                }
            }
            return a;
        }
    }
}
