package com.Stream;
//find the first repeated character using stream.

import java.util.*;
import java.util.stream.Collectors;

//Note:This works, but Collections.frequency(list, ch) scans the entire list each time → O(n²) complexity.
//For large strings, it’s inefficient.
public class FirstRepeatedCharacter {
    public static void main(String[] args) {
        String str = "IndIa is great";

        Character firstRepeatedCharacter = str.chars().mapToObj(ch -> (char)ch).filter(ch -> ch != ' ')
                .map(Character :: toLowerCase)
                .collect(Collectors.collectingAndThen
                        (Collectors.toList()
                                , list -> list.stream()
                                        .filter(ch -> Collections.frequency(list,ch)>1)
                                        .findFirst()
                                        .orElse(null)
                        ));
        System.out.println("First Repeated Character: "+firstRepeatedCharacter);

        //Optimized Version: Using groupingBy + findFirst

        Character firstRepeated=str.chars().mapToObj(ch -> (char)ch).filter(ch -> ch != ' ')
                .map(Character :: toLowerCase)
                .collect(Collectors.groupingBy(ch -> ch, LinkedHashMap::new,Collectors.counting()
                ))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry :: getKey)
                .findFirst()
                .orElse(null);
        System.out.println("First Repeated Character: "+firstRepeated);

        //Using Hashset ->shortest, fastest, cleanest (O(n)).

        Set<Character> seen= new HashSet<>();

        Character firstChar= str.chars().mapToObj(ch -> Character.toLowerCase((char) ch)).filter(ch -> ch != ' ')
                .filter(ch -> !seen.add(ch))
                .findFirst()
                .orElse(null);

        System.out.println("First Repeated Character: "+firstChar);
    }
}
