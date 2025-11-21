package com.data.structures.practice.TwoPointerSlidingwindow.twoSequenceAlignment;

public class ValidPalindromI {
}
class Solution {
    public boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            char a = s.charAt(i);
            if (!isAlphaNum(a)) { i++; continue; }
            char b = s.charAt(j);
            if (!isAlphaNum(b)) { j--; continue; }

            if (toLowerAscii(a) != toLowerAscii(b)) return false;
            i++; j--;
        }
        return true;
    }

    private boolean isAlphaNum(char c) {
        return (c >= 'a' && c <= 'z') ||
                (c >= 'A' && c <= 'Z') ||
                (c >= '0' && c <= '9');
    }
    private char toLowerAscii(char c) {
        // Only map A-Z; digits and lowercase stay unchanged.
        return (c >= 'A' && c <= 'Z') ? (char)(c + 32) : c;
    }
}
