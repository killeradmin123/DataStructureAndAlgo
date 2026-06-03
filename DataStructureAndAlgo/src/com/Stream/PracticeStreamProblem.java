package com.Stream;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PracticeStreamProblem {
    public static void main(String[] args) {
        List<Integer> nums = List.of(1,2,3,4,5,6);
        //filter
        nums.stream().filter(n -> n%2 ==0)
                .forEach(System.out::println);
        //map
        List<String> names = List.of("syed", "java");
        names.stream().map(String::toUpperCase).forEach(System.out::println);

        //sorted
        names.stream().sorted().forEach(System.out::println);

        //collect
        List<Integer> result = nums.stream().filter(n -> n>3).toList();
        result.forEach(System.out::println);

        int sum = nums.stream().reduce(0, Integer::sum);
        System.out.println("Sum: "+sum);
        //count string starting with A
        List<String> name = List.of("Ali","Ahmed","Syed");
        long count = name.stream().filter(s ->s.startsWith("A")).count();
        System.out.println(count);
        //second highest number in nums
        nums.stream().distinct().
                sorted(Comparator.reverseOrder()).skip(1).
                findFirst().ifPresent(n -> System.out.println("Second Highest: "+n));

        //names longer than 4 characters.

        name.stream().filter(s -> s.length()>4).forEach(System.out::println);
        //frequency of character
        String str="Zulfaquar";
        Map<Character, Long> map= str.chars().mapToObj(ch -> (char)ch)
                .collect(Collectors.groupingBy(ch -> ch, Collectors.counting()));

        //Find non-repeated character

        Character ch = str.chars().mapToObj(c->(char)c)
                .filter(c -> Collections.frequency(str.chars().mapToObj(ch1 -> (char)ch1).toList(), c) == 1)
                .findFirst().orElse(null);
    }
}
