package com.data.structures.practice.string;

public class ValidPalindromeOneDelete {
}
class SolutionValidPalindromeOneDelete {

    public boolean validPalindrome(String s) {
        char[] ch = s.toCharArray();
        int n = s.length();
        int i = 0;
        int j = n - 1;
        while (i < j) {
            if (ch[i] == ch[j]) {
                i++;
                j--;
                continue;
            }
            return isPalindrome(ch, i + 1, j) || isPalindrome(ch, i, j - 1);
        }
        return true;
    }

    public boolean isPalindrome(char[] ch, int i, int j) {
        while (i < j) {
            if (ch[i] != ch[j])
                return false;
            i++;
            j--;
        }
        return true;
    }
}