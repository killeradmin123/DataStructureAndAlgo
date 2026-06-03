package com.binarySearch;
// you have given two integer numbers, you have to find the maximum side of square that can be formed with the given two integer.
// suppose a=11,b=21 then output should be 7
// as we can make 3 side of 7 with 21 and 1 side of 7 with 11..
// another example a=40 and b=5 then output should be 10 as we can make 4 side of 10 with 40.
public class findMaxSquareSide {
    public static void main(String[] args) {
        int a=40;
        int b=5;
        System.out.println(findmaxSquareSide(a,b));

    }
    // here we now we have to divide the given a and b to smaller part to find the max side
    // so it can be a/side + b/side >=4 (here we need to choose the side)
    // as we know if the max side can build the square and then all the smaller side as well.
    //so can we use binary search logic here to find the side of the square, if mid(side)
    //is smaller we can update the high to mid+1 or if it is greater we can update low to mid-1.
    private static int findmaxSquareSide(int a, int b) {
        int low=1;
        int high=Math.max(a,b);
        int result=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            int side=a/mid+b/mid;
            if(side>=4){
                result = mid;
                low = mid+1;
            }else{
                high=mid-1;
            }
        }
        return result;
    }
}
