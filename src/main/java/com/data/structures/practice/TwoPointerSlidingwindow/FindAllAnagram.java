package com.data.structures.practice.TwoPointerSlidingwindow;

import java.util.ArrayList;
import java.util.List;

public class FindAllAnagram {
}

class SolutionFindAllAnagram {
    public List<Integer> findAnagrams(String s, String p) {
        int[] need = new int[26];// to keep char count of p
        int[] win = new int[26];// to keep char count of p's anagram in s
        int kind = 0;
        int match = 0;
        int n = s.length();
        int m = p.length();
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            need[p.charAt(i) - 'a']++;
        }
        for (int i = 0; i < 26; i++) {
            if (need[i] > 0)
                kind++;
        }
        //perform sliding window
        //when window reached the length of p then move the pos of length

        int l = 0, r = 0;
        while (r < n) {
            char ch = s.charAt(r);
            int idx = ch - 'a';



            //window len reached
            if (r - l + 1 > m) {
                char lc = s.charAt(l);
                int out = lc - 'a';
                if (need[out] > 0 && win[out] == need[out]) {
                    --match;
                }
                --win[out];
                l++;
            }
            if (r - l + 1 == m && kind == match)
                res.add(l);
            r++;
        }
        return res;
    }
}
