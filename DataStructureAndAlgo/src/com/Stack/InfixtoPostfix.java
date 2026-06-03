package com.Stack;

import java.util.Stack;

public class InfixtoPostfix {
    static int precedence(char ch){
        return switch (ch) {
            case '+', '_' -> 1;
            case '*', '/' -> 2;
            case '^' -> 3;
            default -> -1;
        };
    }
    public static String infixToPostfix(String s){
        StringBuilder str= new StringBuilder();
        Stack<Character> stack=new java.util.Stack<>();

        for(int i=0;i<s.length();++i){
            char ch=s.charAt(i);
            if(Character.isLetterOrDigit(ch))
                str.append(ch);
            else if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '('){
                    str.append(stack.pop());
                }
                System.out.println("( pop           "+ str+ ch +i);
                stack.pop();
            } else{
                while (!stack.isEmpty() && precedence(ch)<= precedence(stack.peek())){
                    if(stack.peek() == '('){
                        stack.pop();break;
                    }else
                        str.append(stack.pop());
                }
                stack.push(ch);
            }
        }
        while(!stack.isEmpty()){
            if(stack.peek() == ')'){
                return "Invalid Expression";
            }
            str.append(stack.pop());
        }
        return str.toString();
    }
}
