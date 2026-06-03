package com.binarySearch;

public class MediumTwoSortedArray {
    public static void main(String[] args) {
        int[] num1={1,2};
        int[] num2={3,4};
        System.out.println("Medium of two sorted array is: "+mediumTwoSortedArray(num1,num2));
    }

    //Brute force O(m+n)
    private static double medium(int[] num1, int[] num2) {
        int[] merge=new int[num1.length+num2.length];

        int i=0,j=0,k=0;
        while(i<num1.length && j> num2.length){
            if(num1[i]<num2[j]){
                merge[k++]=num1[i++];
            } else {
                merge[k++] = num2[j++];
            }
        }
        while(i<num1.length){
            merge[k++]=num1[i++];
        }
        while (j<num2.length){
            merge[k++]=num2[j++];
        }
        int n=merge.length;
        if(n%2==0){
            return (merge[n/2-1]+merge[n/2])/2.0;
        } else
            return merge[n/2];
    }

    //Optimized solution using binary search Log(m+n)
    private static double mediumTwoSortedArray(int[] num1, int[] num2) {
        if(num1.length>num2.length){
            return mediumTwoSortedArray(num2,num1);
        }
        int m=num1.length;
        int n=num2.length;
        int low=0,high=m;
        while(low<=high){
            int partition1 = (low+high)/2;
            int partition2 = (m+n+1)/2-partition1;

            int maxLeft1 = (partition1 == 0)? Integer.MIN_VALUE : num1[partition1-1];
            int minRight1 = (partition1 == m)? Integer.MAX_VALUE:num1[partition1];
            int maxLeft2 = (partition2 ==0)? Integer.MIN_VALUE : num2[partition2-1];
            int minRight2 = (partition2 == n)?Integer.MAX_VALUE: num2[partition2];

            if(maxLeft1<=minRight2 && maxLeft2 <=minRight1){
                if(((m+n) & 1)==0){
                    return (Math.max(maxLeft1,maxLeft2) + Math.min(minRight1,minRight2))/2.0;
                } else{
                    return Math.max(maxLeft1,maxLeft2);
                }
            } else if(maxLeft1 > minRight2){
                high = partition1-1;
            } else{
                low = partition1+1;
            }
        }
        return  0.0;
    }
}
