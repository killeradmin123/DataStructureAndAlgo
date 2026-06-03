package com.array.leetcode;

//The "Rotate Image" problem on LeetCode is a classic algorithm question where you're given an n x n 2D matrix that represents an image.
//        You need to rotate the image by 90 degrees clockwise in-place,
//        meaning you should modify the input matrix without using extra space for another matrix.
//        Problem Description:
//        You are given an n x n 2D matrix representing an image, and you need to rotate the image by 90 degrees (clockwise).

//To rotate the matrix by 90 degrees clockwise:
//        Transpose the matrix: Convert rows into columns (i.e., swap matrix[i][j] with matrix[j][i]).
//        Reverse each row: Reverse the elements in each row after the transposition.

public class RotateArray {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        for (int[] ints : matrix) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(ints[j] + " ");
            }
            System.out.println();
        }
        System.out.println();
        rotate(matrix);

        // Print rotated matrix
        for (int[] ints : matrix) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(ints[j] + " ");
            }
            System.out.println();
        }
    }

    private static void rotate(int[][] matrix) {
        int n=matrix.length;
        //Transpose the matrix
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        for(int i=0;i<n;i++){
            reverseRow(matrix[i]);
        }
    }
    //Helper method
    private static void reverseRow(int[] row) {
        int start=0, end=row.length-1;
        while(start<end){
            int temp=row[start];
            row[start]=row[end];
            row[end]=temp;
            start++;
            end--;
        }

    }
}
