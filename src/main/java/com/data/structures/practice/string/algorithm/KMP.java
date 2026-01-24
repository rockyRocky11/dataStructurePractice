package com.data.structures.practice.string.algorithm;

import java.util.Arrays;

public class KMP {
    public static void main(String[] args) {
        String p="ABABAB";
        String t = "ABABABC";
        System.out.println(StringMatch(p, t));
    }

    public static boolean StringMatch(String p , String  t){
        int m = p.length();
        int n = t.length();
        int[] lps = new int[m];

        //build lps table
        for(int i=1, len =0;i<m;){
            if(p.charAt(i) == p.charAt(len)){
                lps[i++]=++len;
            }else if(len>0){
                len = lps[len-1];
            }else{
                lps[i++]=0;
            }
        }
        System.out.println(Arrays.toString(lps));

        //String search
        int i=0, j=0;
        while(i<n){
            if(t.charAt(i)== p.charAt(j)) {
                i++;
                j++;
                if(j == m){
                    return true;
                }
            }else if(j>0){
                j = lps[j-1];
            }else{
                i++;
            }
        }
        return false;
    }
}


// KMP (Knuth–Morris–Pratt) pattern matching:
// Time: O(n + m), Space: O(m)
// n = text length, m = pattern length
class KMPProper {

    // Returns the first index where pattern appears in text, or -1 if not found.
    public static int indexOf(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        // Edge cases
        if (m == 0) return 0;         // empty pattern -> match at 0
        if (n == 0) return -1;        // empty text but pattern not empty -> no match

        // Precompute lps[]: longest proper prefix which is also suffix for each prefix of pattern
        int[] lps = buildLps(pattern);

        int i = 0; // pointer in text
        int j = 0; // pointer in pattern

        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                // Characters match, move both pointers
                i++;
                j++;

                // Full pattern matched
                if (j == m) {
                    return i - m; // starting index of match in text
                }
            } else {
                // Mismatch case
                if (j > 0) {
                    // Instead of resetting j to 0, use lps table to "jump"
                    // to the next best candidate prefix length.
                    j = lps[j - 1];
                } else {
                    // j == 0, we have no prefix to fall back to, so just move i
                    i++;
                }
            }
        }
        // No match found
        return -1;
    }

    // Build the LPS (Longest Prefix Suffix) array for the pattern.
    //
    // lps[i] = length of the longest proper prefix of pattern[0..i]
    //          which is also a suffix of pattern[0..i].
    //
    // Example: pattern = "ababa"
    // prefixes: "a", "ab", "aba", "abab", "ababa"
    // lps:       0    0     1      2       3
    private static int[] buildLps(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];

        // length of the previous longest prefix-suffix
        int len = 0;

        // lps[0] is always 0, we start from i = 1
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                // We extended the current prefix-suffix by one character
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len > 0) {
                    // Fallback: try the shorter prefix that is also suffix
                    // (like jumping in a failure function)
                    len = lps[len - 1];
                } else {
                    // No proper prefix-suffix available, so lps[i] = 0
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }

    // Quick test
    public static void main(String[] args) {
        String text = "abxabcabcaby";
        String pattern = "abcaby";
        int idx = indexOf(text, pattern);
        System.out.println(idx); // expected: 6
    }
}
