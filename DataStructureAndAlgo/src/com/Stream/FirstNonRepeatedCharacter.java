package com.Stream;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharacter {
    public static void main(String[] args) {
        String str = "I am using leetcode";
        System.out.println(firstNonRepeatedCharacter(str));
    }

    private static Object firstNonRepeatedCharacter(String str) {
        if(str ==null || str.isEmpty()){
            return null;
        }
        return str.chars().filter(c -> !Character.isWhitespace(c))
                .map(Character::toLowerCase)
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(
                        c->c, LinkedHashMap::new,Collectors.counting()
                )).entrySet().stream()
                .filter(c->c.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }
}
