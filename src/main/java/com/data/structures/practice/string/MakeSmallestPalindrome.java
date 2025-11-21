package com.data.structures.practice.string;

public class MakeSmallestPalindrome {
}
class Solution {
    public String makeSmallestPalindrome(String s) {

        char[] ch = s.toCharArray();

        int i=0;
        int j=ch.length-1;
        while(i<j){
            if(ch[i] != ch[j]){
                char c = (char)Math.min(ch[i], ch[j]);
                ch[i]=c;
                ch[j]=c;
            }
            i++;
            j--;
        }
        return new String(ch);
    }
}

class SolutionSmallestGreater {
    public String smallestGreaterPalindromeAtLeast(String s) {
        int n = s.length();
        char[] t = s.toCharArray();

        // 1) Mirror left -> right
        for (int i = 0; i < n / 2; i++) {
            t[n - 1 - i] = t[i];
        }
        String mirrored = new String(t);
        if (mirrored.compareTo(s) >= 0) return mirrored;

        // 2) Bump from middle towards left (rightmost possible position)
        int i = (n - 1) / 2;  // middle for odd; left-middle for even
        while (i >= 0 && t[i] == 'z') {
            i--;
        }
        // Given we got here, there must exist an i to bump (mirror was < s).
        // Increase t[i], mirror it, and minimize inside to 'a'.
        t[i] = (char)(t[i] + 1);
        t[n - 1 - i] = t[i];

        // Minimal fill inside the bumped pair
        int L = i + 1, R = n - 2 - i;
        while (L <= R) {
            t[L++] = 'a';
            t[R--] = 'a';
        }
        return new String(t);
    }
}
