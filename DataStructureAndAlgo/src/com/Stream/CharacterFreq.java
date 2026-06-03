package com.Stream;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CharacterFreq {
    public static void main(String[] args) {
        List<String> input= Arrays.asList("aa", "bb", "aa", "cb", "bb");

        input.forEach(str->{
            Map<Character,Long> freqMap = str.chars().mapToObj(c->(char)c)
                    .collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()));
            System.out.println(freqMap);
        });
    }
}
