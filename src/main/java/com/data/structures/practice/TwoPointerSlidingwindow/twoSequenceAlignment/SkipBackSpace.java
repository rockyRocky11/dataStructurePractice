package com.data.structures.practice.TwoPointerSlidingwindow.twoSequenceAlignment;

public class SkipBackSpace {
}
class SolutionSkipBackSpace {
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1, j = t.length() - 1;
        int skipS = 0, skipT = 0;

        while (i >= 0 || j >= 0) {
            // Move i to next valid char in s
            while (i >= 0) {
                if (s.charAt(i) == '#') { skipS++; i--; }
                else if (skipS > 0) { skipS--; i--; }
                else break;  // s[i] is a valid char
            }

            // Move j to next valid char in t
            while (j >= 0) {
                if (t.charAt(j) == '#') { skipT++; j--; }
                else if (skipT > 0) { skipT--; j--; }
                else break;  // t[j] is a valid char
            }

            // Compare current valid chars (or lack thereof)
            if (i >= 0 && j >= 0) {
                if (s.charAt(i) != t.charAt(j)) return false;
            } else {
                // One string has a char, the other doesn't
                if (i >= 0 || j >= 0) return false;
            }

            i--; j--;  // move to previous chars
        }
        return true;
    }
}
