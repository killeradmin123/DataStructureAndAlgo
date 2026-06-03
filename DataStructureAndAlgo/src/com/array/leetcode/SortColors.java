package com.array.leetcode;

//Given an array nums with n objects colored red, white, or blue, sort them in-place so that objects of the same color are adjacent,
// with the colors in the order red, white, and blue.
//        We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.
//
//        You must solve this problem without using the library's sort function.
//        Example 1:
//
//        Input: nums = [2,0,2,1,1,0]
//        Output: [0,0,1,1,2,2]
//        Example 2:
//        Input: nums = [2,0,1]
//        Output: [0,1,2]
public class SortColors {
    public static void main(String[] args) {
        int[] num = {2, 0,0,0,1, 2, 1, 1, 0};
        //int result[] = sortColor(num);
        int[] result =sortColorV1(num);
        for (int x : result)
            System.out.print(x + " ");
    }

    //time complexity will be O(2*n) because we are looping two times.
    private static int[] sortColor(int[] num) {
        int countZero = 0;
        int countOne = 0;
        int countTwo = 0;

        for (int j : num) {
            if (j == 0) {
                countZero += 1;
            } else if (j == 1) {
                countOne += 1;
            } else {
                countTwo += 1;
            }
        }
        for (int i = 0; i < num.length; i++) {
            if (countZero != 0) {
                num[i] = 0;
                countZero--;
            } else if (countOne != 0) {
                num[i] = 1;
                countOne--;
            } else {
                num[i] = 2;
                countTwo--;
            }
        }
        return num;
    }
    //Dutch Algorithm:
    //Take three-pointers, namely - low, mid, high.
    //We use low and mid-pointers at the start, and the high pointer will point at the end of the given array.
    //CASES :
    //If array [mid] =0, then swap array [mid] with array [low] and increment both pointers once.
    //If array [mid] = 1, then no swapping is required. Increment mid-pointer once.
    //If array [mid] = 2, then we swap array [mid] with array [high] and decrement the high pointer once.
    private static int[] sortColorV1 (int[] num){
        int low=0;
        int mid=0;
        int high= num.length-1;

        while(mid<= high){
            if(num[mid] == 0){
                int temp = num[mid];
                num[mid++]= num[low];
                num[low++]=temp;
            } else if (num[mid] == 1) {
                mid++;
            } else{
                int temp=num[mid];
                num[mid]=num[high];
                num[high--]=temp;
            }
        }
        return num;
    }
}



