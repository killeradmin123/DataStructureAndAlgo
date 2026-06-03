package com.Stack;
////12 6 8 9 9 5 11 5 5 9 6 11
import java.util.Date;
import java.util.Stack;

public class Test {
    public static void main(String[] args) throws Exception {
        String s="(){}[((){)]";
        System.out.println(validate(s));
    }

    private static boolean validate(String s) {
       Stack<Character> stack = new Stack<>();

       for(char c:s.toCharArray()){
           if(c =='(' || c == '{' || c=='['){
               stack.push(c);
           } else{
               if(stack.isEmpty())
                   return false;
               char top=stack.pop();
               if((c==')' && top!='(') || (c == '}' && top!= '{') || (c == ']' && top!= '[')){
                   return false;
               }
           }
       }
       return true;
    }
}
