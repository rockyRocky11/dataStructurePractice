package com.data.structures.practice.stack.problems;

import java.util.ArrayDeque;
import java.util.Deque;

public class RemoveDupCharSubSeq {
}
class SolutionRemoveDupCharSubSeq {
    public String smallestSubsequence(String s) {
        int[] freq = new int[26];
        int n = s.length();
        for (int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;
        }
        boolean[] used = new boolean[26];
        Deque<Character> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            freq[c - 'a']--;
            if (used[c-'a'])
                continue;
            while (!dq.isEmpty() && dq.peekLast() > c && freq[dq.peekLast() - 'a'] > 0) {
                char c1 = dq.pollLast();
                used[c1-'a']=false;
            }

            dq.addLast(c);
            used[c-'a']=true;

            //System.out.println(dq);
        }
        StringBuilder sb = new StringBuilder();
        while (!dq.isEmpty()) {
            sb.append(dq.pollFirst());
        }
        return sb.toString();
    }
}