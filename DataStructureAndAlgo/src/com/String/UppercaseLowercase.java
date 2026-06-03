package com.String;

public class UppercaseLowercase {
    public static void main(String[] args) {
        String s="AcB7ghZ1XC";
        //output: aCbGHzxc;
        System.out.println(convertCases(s));
        System.out.println(convertCasesUsingAscii(s));
    }

    private static String convertCases(String s) {
        if(s.isEmpty()) return "Enter valid input";
        StringBuilder result=new StringBuilder();
        for(Character ch:s.toCharArray()){
            if(Character.isUpperCase(ch))
                result.append(Character.toLowerCase(ch));
            else if(Character.isLowerCase(ch)){
                result.append(Character.toUpperCase(ch));
            } else
                result.append(ch);
        }
        return result.toString();
    }
    //using ascii value
    private static String convertCasesUsingAscii(String s) {
        if(s.isEmpty()) return "Enter valid input";
        StringBuilder result=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch >='A' && ch<='Z')
                result.append((char)(ch+32));
            else if(ch >='a' && ch<='z'){
                result.append((char)(ch-32));
            } else
                result.append(ch);
        }
        return result.toString();
    }
}
