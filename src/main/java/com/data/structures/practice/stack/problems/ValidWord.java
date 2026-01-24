package com.data.structures.practice.stack.problems;

import java.util.ArrayDeque;

public class ValidWord {
}

class SolutionBestSolution {
    public boolean isValid(String s) {

        int n = s.length();

        ArrayDeque<Character> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'c') {

                if (dq.size() < 2)
                    return false;
                char b = dq.pop();
                char a = dq.pop();
                if (b != 'b' || a != 'a')
                    return false;

            } else {
                dq.push(s.charAt(i));
            }
            //System.out.println(dq);

        }
        return dq.isEmpty();
    }
}

class SolutionMyCode {
    public boolean isValid(String s) {

        int n = s.length();

        ArrayDeque<Character> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (i < n - 1 && !dq.isEmpty() && dq.peek() == 'a' && s.charAt(i) == 'b' && s.charAt(i + 1) == 'c') {
                dq.pop();
                i += 2;
            }

            while (i < n && !dq.isEmpty() && s.charAt(i) == 'c' && dq.size() > 1 && dq.peek() == 'b') {
                dq.pop();
                if (dq.peek() != 'a') {
                    dq.push('b');
                    break;
                }
                dq.pop();

                i++;
            }
            if (i < n)
                dq.push(s.charAt(i));
        }
        return dq.isEmpty();
    }
}

class SolutionWithoutWhile {
    public boolean isValid(String s) {

        int n = s.length();

        ArrayDeque<Character> dq = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            if (dq.size() >= 3) {
                char c = dq.pop();
                char b = dq.pop();
                char a = dq.pop();
                if (c != 'c' || b != 'b' || a != 'a') {
                    dq.push(a);
                    dq.push(b);
                    dq.push(c);
                }

            }
            if (i < n)
                dq.push(s.charAt(i));
            //System.out.println(dq);

        }
        return dq.isEmpty();
    }
}
