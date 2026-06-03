package com.Stack;

import java.util.Stack;

public class DailyTemperature {
    public static void main(String[] args) {
        int[] temp={73,74,75,71,69,72,76,73};
        int[] result=dailyTemperatures(temp);
    }

    private static int[] dailyTemperatures(int[] temperatures) {
        int n=temperatures.length;
        int[] result=new int[n];
        Stack<Integer> stack= new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() &&
                    temperatures[stack.peek()] <= temperatures[i]) {
                stack.pop();
            }

            if (!stack.isEmpty()) {
                result[i] = stack.peek() - i;
            }
            stack.push(i);
        }
        return result;
    }
}
