package com.array;

import java.util.ArrayList;
import java.util.Arrays;
//input is having the subArray inside the array, write a method that should return the final accumulated array.

public class FlatteredArray {
    public static void main(String[] args) throws Exception {
        Object[] array = {1, 2, new Object[]{3, 4, new Object[]{5}, 6, 7}, 8, 9, 10};

        Integer[] flattenedArray = flatten(array);

        System.out.println(Arrays.toString(flattenedArray));
    }

    private static Integer[] flatten(Object[] inputArray) {
        ArrayList<Integer> flattenedList = new ArrayList<>();

        // Iterate over the input array to flatten it
        for (Object value : inputArray) {
            if (value instanceof Object[]) {
                // Recursively flatten nested arrays
                flattenedList.addAll(Arrays.asList(flatten((Object[]) value)));
            } else if (value instanceof Integer) {
                // Add integers to the list
                flattenedList.add((Integer) value);
            } else {
                throw new IllegalArgumentException("Invalid type in array");
            }
        }

        // Convert the ArrayList to an Integer array
        return flattenedList.toArray(new Integer[0]);
    }
}
