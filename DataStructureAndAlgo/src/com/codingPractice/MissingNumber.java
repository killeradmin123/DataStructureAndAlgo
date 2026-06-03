package com.codingPractice;
//Find the missing number from a list of numbers from 1 to N in a sequence
//constraints:
//input: array of numbers 1 to N, no duplicate, sorted array
//output: find the missing number

//O(1)->O(logn)->o(n)->O(nlogn)->O(n^2)-> O(2^n)
public class MissingNumber {
    public static void main(String[] args) {
        int[] a={1,2,3,5,6};
        System.out.println(findMissing(a));
    }

    private static int findMissing(int[] a) {
        int left=0;
        int right=a.length-1;

        while(left<=right){
            int mid= left+(right-left)/2;

            if(a[mid] == mid + 1){
                left = mid+1;
            } else{
                right = mid-1;
            }
        }
        return left+1;
    }
}
