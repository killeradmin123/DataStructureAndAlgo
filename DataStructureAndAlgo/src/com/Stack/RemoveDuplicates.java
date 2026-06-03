package com.Stack;

import java.util.Stack;
import java.util.stream.Collectors;

public class RemoveDuplicates {
    public static void main(String[] args) {
        String s="abbaca";
        System.out.println(removeDuplicates(s));
    }

    private static String removeDuplicates(String s) {
        Stack<Character> stack = new Stack<>();
        for(char ch:s.toCharArray()){
            if(!stack.isEmpty() && ch == stack.peek()){
                stack.pop();
            } else {
                stack.push(ch);
            }
        }
        return stack.isEmpty()?"no remaining value present":stack.stream().map(String::valueOf)
                .collect(Collectors.joining());
    }
}
