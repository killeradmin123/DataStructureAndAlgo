package com.Stream;

import java.util.*;
import java.util.stream.Collectors;

public class SecondLargestWord {
    public static void main(String[] args) {
        String str="I am here for Uber Interview";

        Map<Integer, List<String>> grouped=
                Arrays.stream(str.split(" ")).
                        collect(Collectors.groupingBy(String::length));

        Optional<Integer> secondMaxLength =
                grouped.keySet().stream().distinct().sorted((a, b) -> b - a).skip(1).findFirst();
        List<String> result=
                secondMaxLength.map(grouped::get).orElse(List.of());
        System.out.println("Second Largest Word(s): "+result);


        //Another way:
        List<String> secondLargestWords = Arrays.stream(str.split(" "))
                        .collect(Collectors.groupingBy(String::length)).entrySet().stream()
                        .distinct().sorted((a,b)->b.getKey()-a.getKey())
                        .skip(1)
                        .findFirst()
                                .map(Map.Entry::getValue).orElse(List.of());
        System.out.println("Second Largest Word: "+secondLargestWords);
    }
}

