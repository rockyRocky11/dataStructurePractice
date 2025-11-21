package com.data.structures.practice.TwoPointerSlidingwindow.twoSequenceAlignment;

public class IsSubsequence {
}

class SolutionNormal {
    public boolean isSubsequence(String s, String t) {
        int m = s.length(), n = t.length();
        if (m == 0) return true;
        if (n < m) return false;

        int i = 0, j = 0;
        while (i < m && j < n) {
            if (s.charAt(i) == t.charAt(j)) i++;
            j++;
        }
        return i == m;
    }
}

//Follow up: Suppose there are lots of incoming s, say s1, s2, ..., sk where k >= 109, and you want to check one by one to see if t has its subsequence. In this scenario, how would you change your code?
class SolutionUsingPosition {
    public boolean isSubsequence(String s, String t) {
        int m = s.length(), n = t.length();
        if (m == 0) return true;
        if (n < m) return false;

        int pos =-1;
        for(int i=0;i<m;i++){
            pos = t.indexOf(s.charAt(i), pos+1);
            if(pos ==-1)return false;
        }
        return true;
    }
}
