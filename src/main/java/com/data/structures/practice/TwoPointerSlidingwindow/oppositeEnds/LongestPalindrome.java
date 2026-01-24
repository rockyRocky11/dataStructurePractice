package com.data.structures.practice.TwoPointerSlidingwindow.oppositeEnds;

public class LongestPalindrome {
}
class SolutionLongestPalindrome {
    //Time O(2N^2)
    public String longestPalindrome(String s) {
        String res = "";
        int n = s.length();

        //Palindrome can be checked by expanding outwards either from 1 char - ODD and 2 char even

        for (int start = 0; start < n; start++) {

            String odd = findPalindrome(s, start, start);
            String even = findPalindrome(s, start, start + 1);

            String temp = odd.length() > even.length() ? odd : even;

            if (temp.length() > res.length())
                res = temp;

        }
        return res;

    }

    public String findPalindrome(String s, int l, int r) {

        while (r < s.length() && l >= 0 && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }
        return s.substring(l + 1, r);
    }

}