package com.data.structures.practice.TwoPointerSlidingwindow.twoSequenceAlignment;

import java.util.*;
public class NumberOfSubSequence {
}
class SolutionNumberOfSubSequence {
    public int numMatchingSubseq(String s, String[] words) {

        Map<Integer, List<Integer>> store = new HashMap<>();
        buildStore(store, s);
        // System.out.println(store);
        int ans = 0;
        for (String t : words) {
            if (isSubsequence(store, t))
                ans++;
        }
        return ans;
    }

    public boolean isSubsequence(Map<Integer, List<Integer>> store, String t) {
        //System.out.print(t + " ");
        int pos = -1;
        for (Character ch : t.toCharArray()) {
            int c = ch;
            //System.out.println("pos " + pos + " ");
            if (!store.containsKey(c))
                return false;
            List<Integer> ls = store.get(c);
            // System.out.println(ls);
            int newPos = findUpperBound(ls, pos);
            //System.out.println("newPos " + newPos + " ");

            if (newPos == -1)
                return false;
            pos = newPos;
        }
        // System.out.print(" " + true);
        // System.out.println();
        return true;
    }

    // Return the smallest value in ls that is > x; else -1
    public int findUpperBound(List<Integer> ls, int x) {
        int start = 0;
        int end = ls.size();
        while (start < end) {
            int mid = (start + end) / 2;
            if (ls.get(mid) <= x) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }
        return start == ls.size() ? -1 : ls.get(start);
    }

    public void buildStore(Map<Integer, List<Integer>> store, String s) {
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i);
            //System.out.println(c);
            store.computeIfAbsent(c, k -> new ArrayList<>()).add(i);
            //System.out.println(store);
        }
    }
}