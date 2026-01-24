package com.data.structures.practice.hashtable.problems;

import java.util.HashMap;
import java.util.Map;
public class LongestPalindrome {
}
class SolutionLongestPalindrome {
    public int longestPalindrome(String[] words) {

        int mid = 0;
        int match = 0;
        Map<String, Integer> map = new HashMap<>();
        for (String s : words) {

            String rev = ""+s.charAt(1)+s.charAt(0);

            if (!map.containsKey(rev) || map.get(rev) == 0) {
                if (s.equals(rev)) {
                    mid++;
                }

                map.merge(s, 1, Integer::sum);

            } else if (map.get(rev) > 0) {
                if (s.equals(rev) && mid > 0) {
                    mid--;
                }
                match++;
                map.merge(rev, -1, Integer::sum);
            }
        }
        //System.out.println(match);
        //System.out.println(mid);
        //System.out.println(map);

        return ( match * 4 ) + (mid != 0 ? 2 : 0);
    }
}

class SolutionArrayMethod {
    public int longestPalindrome(String[] words) {

        boolean hasCenter = false;
        int pairs = 0;
        int[][] store = new int[26][26];
        for (String s : words) {

            int a = s.charAt(0) - 'a';
            int b = s.charAt(1) - 'a';

            if (store[b][a] > 0) {
                pairs++;
                store[b][a]--;

            } else {
                store[a][b]++;
            }
        }
        for (int i = 0; i < 26; i++) {
            if (store[i][i] > 0) {
                hasCenter = true;
                break;
            }

        }

        return (pairs * 4) + (hasCenter == true ? 2 : 0);
    }
}