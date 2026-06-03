package com.Stream;
import java.util.Map;
import java.util.stream.Collectors;

public class CountCharacter {
    public static void main(String[] args) {
        String str = "aabcdeff";
        countCharacter(str);
    }

    private static void countCharacter(String str) {
        Map<Character, Long> result = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        result.forEach((ch,count) -> System.out.println(ch +"-> "+count));
    }
}
