package com.sortingAlgo;
/*
| Case       | Time  |
| ---------- | ----- |
| Best Case  | O(n²) |
| Average    | O(n²) |
| Worst Case | O(n²) |
 */
import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int a[]={19,5,38,45};
        selectionSort(a);
        Arrays.stream(a).forEach(n ->System.out.print(n+ " "));
    }

    private static int[] selectionSort(int[] a) {
        for(int i=0;i<a.length;i++){
            int min_index=i;
            for(int j=i+1;j<a.length;j++){
                if(a[j]<a[min_index]){
                    min_index=j;
                }
            }
            int temp=a[i];
            a[i]=a[min_index];
            a[min_index]=temp;
        }
        return a;
    }
}
