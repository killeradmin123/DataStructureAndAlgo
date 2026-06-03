package com.array.leetcode;

//This will return the only odd value the array is having
//Input: arr[] = [1, 1, 2, 2, 2]
//        Output: 2
// value will be on contiguous
public class getSingle {
    private static int oddValue(int[] a) {
        if(a.length==1)
            return a[0];
        int count=0;
        int first=0,sec=0;
        for(int i=0;i<a.length;i++){
            if(a[first]==a[sec]){
                count++;
                sec++;
            }
            else {
                //System.out.println(count);
                if(count%2!=0) {
                    System.out.println(a[first]);
                    return a[first];
                }
                first = sec;
               // System.out.println("first->"+first+" second->"+sec);
                count=0;
            }
        }
        return a[sec];
    }
    //let's write a method that should work for unsorted array and space complexity should be O(1)
    public static void main(String[] args) {
        int[] array={1,1,2,2,9,3,3,3};
        System.out.println("The only odd times value is : "+ oddValue(array));
    }
}
