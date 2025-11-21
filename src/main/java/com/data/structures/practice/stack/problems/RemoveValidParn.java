package com.data.structures.practice.stack.problems;

import java.util.*;

public class RemoveValidParn {
}


class SolutionRemoveValidParn {
    public String minRemoveToMakeValid(String s) {
        int n = s.length();
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c != '(' && c != ')')
                continue;
            if (!dq.isEmpty() && c == ')' && s.charAt(dq.peek()) == '(') {
                dq.pop();
            } else {
                dq.push(i);
            }
        }

        boolean[] remove = new boolean[n];
        while (!dq.isEmpty()) {
            remove[dq.pop()] = true;
        }

        List<Character> ls = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (remove[i])
                continue;
            sb.append(s.charAt(i));
        }

        return sb.toString();

    }
}

class SolutionTwoPass {
    public String minRemoveToMakeValid(String s) {
        StringBuilder sb = new StringBuilder();
        int open = 0;
        // pass 1: drop extra ')'
        for (char c : s.toCharArray()) {
            if (c == '(') { open++; sb.append(c); }
            else if (c == ')') {
                if (open > 0) { open--; sb.append(c); }
            } else sb.append(c);
        }
        // pass 2: drop extra '(' from the end
        StringBuilder res = new StringBuilder(sb.length());
        for (int i = sb.length() - 1; i >= 0; i--) {
            char c = sb.charAt(i);
            if (c == '(' && open-- > 0) continue; // skip surplus '('
            res.append(c);
        }
        return res.reverse().toString();
    }
}
