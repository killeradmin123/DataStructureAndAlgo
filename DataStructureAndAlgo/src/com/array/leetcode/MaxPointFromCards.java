package com.array.leetcode;
//Leetcode-1423
//There are several cards arranged in a row, and each card has an associated number of points.
// The points are given in the integer array cardPoints.
//In one step, you can take one card from the beginning or from the end of the row. You have to take exactly k cards.
//Your score is the sum of the points of the cards you have taken.
//Given the integer array cardPoints and the integer k, return the maximum score you can obtain.
public class MaxPointFromCards {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5,6,1};
        int k=3;
        System.out.println("Max points you can obtain from the cards: "+ maxScore(a,k));
    }

    private static int maxScore(int[] a, int k) {
        int maxSum=0,rsum=0,lsum=0;
        int rightIndex=a.length-1;
        //calculate the sum of cards that will pick from the left side only
        for(int i=0;i<k;i++){
            lsum+=a[i];
        }
        maxSum=lsum;
        //Now will be removing one card from left and will add right sum card value and also will keep hold the max sum.
        for (int i=k-1;i>=0;i--){
            lsum=lsum-a[i];
            rsum=rsum+a[rightIndex--];
            maxSum=Math.max(maxSum,lsum+rsum);
        }
        return maxSum;
    }
}
