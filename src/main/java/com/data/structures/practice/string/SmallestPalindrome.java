package com.data.structures.practice.string;

import java.util.*;
public class SmallestPalindrome {
}

//O(n)
class SolutionCountingArrayMethod {
    public String smallestPalindrome(String s) {
        int n = s.length();
        int[] cnt = new int[26];
        for (char ch : s.toCharArray()) {
            cnt[ch - 'a']++;
        }
        int i = 0, j = n - 1;
        char[] res = new char[n];
        for (int c = 0; c < 26; c++) {
            while (cnt[c] >= 2) {
                res[i++] = res[j--] = (char) ('a' + c);
                cnt[c] -= 2;
            }
        }
        if ((n & 1) == 1) {
            for (int c = 0; c < 26; c++) {
                if (cnt[c] == 1) {
                    res[i++] = (char) ('a' + c);
                    break;
                }
            }
        }
        return new String(res);
    }
}

class SolutionSmallestPalindrome {
    public String smallestPalindrome(String s) {

        int n = s.length();
        int m = n/2;
        char[] ch = s.substring(0, m).toCharArray();
        Arrays.sort(ch);
        String res = new String(ch);
        StringBuilder sb = new StringBuilder(res);
        if(n%2==1){
            res+=s.charAt(m)+"";
        }

        return res+sb.reverse().toString();
    }
}