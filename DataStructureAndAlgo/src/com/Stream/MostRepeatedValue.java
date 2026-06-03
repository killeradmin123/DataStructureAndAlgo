package com.Stream;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostRepeatedValue {
    public static void main(String[] args) {
        Integer[] arr = {1, 2, 3, 2, 4, 1, 2, 3, 3, 3};

        //count frequency
        Map<Integer, Long> frequencyMap = Arrays.stream(arr)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(frequencyMap);

        //Find max frequency
        long maxCount = frequencyMap.values()
                .stream()
                .max(Long::compare).orElse(0L);
        System.out.println(maxCount);

        //Print elements with max frequency
        frequencyMap.entrySet()
                .stream().filter(e -> e.getValue() == maxCount)
                .forEach(entry -> System.out.println(entry.getKey() +" -> "+entry.getValue()));
    }
}