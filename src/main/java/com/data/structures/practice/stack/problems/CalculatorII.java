package com.data.structures.practice.stack.problems;

import java.util.*;
public class CalculatorII {
}
// String s = " 3+5 / 2 ";

class SolutionCalculatorII {
    public int calculate(String s) {

        Deque<Integer> stack = new ArrayDeque<>();
        int n = s.length();
        int num2 = 0;
        char sign = '+';
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {// is digit
                num2 = num2 * 10 + (c - '0');
            }
            if ((c != ' ' && (c == '+' || c == '-' || c == '*' || c == '/')) || i == n - 1) {
                if (sign == '*') {
                    int num1 = stack.pollLast();
                    stack.addLast(num1 * num2);
                } else if (sign == '/') {
                    int num1 = stack.pollLast();
                    stack.addLast(num1 / num2);
                } else if (sign == '+') {
                    stack.addLast(num2);
                } else if (sign == '-') {
                    stack.addLast(-num2);
                }
                sign = c;
                num2 = 0;
            }
            //System.out.println(stack);
        }

        int ans = 0;
        while (!stack.isEmpty()) {
            ans += stack.pollLast();
        }
        return ans;
    }
}