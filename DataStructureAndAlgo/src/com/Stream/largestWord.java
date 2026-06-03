package com.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class largestWord {
    public static void main(String[] args) {
        String str="I am here for Uber Interview Interview Interview";

        Map<Integer, List<String>> grouped = Arrays.stream(str.split(" "))
                .collect(Collectors.groupingBy(String::length));
        System.out.println(grouped);

        Optional<Integer> maxLength = grouped.keySet().stream().distinct().max((a, b) -> a-b);
        System.out.println(maxLength);

        List<String> result = maxLength.map(grouped::get).orElse(List.of());
        System.out.println(result);


        List<String> LongestWord= Arrays.stream(str.split(" "))
                .collect(Collectors.groupingBy(String::length))
                .entrySet().stream()
                .distinct().max((x,y)-> x.getKey()-y.getKey())
                .stream().findFirst()
                .map(Map.Entry::getValue)
                .orElse(List.of());
       // System.out.println(LongestWord);
        LongestWord.forEach(System.out::println);
    }
}
