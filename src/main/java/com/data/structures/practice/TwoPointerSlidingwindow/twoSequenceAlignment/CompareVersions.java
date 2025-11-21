package com.data.structures.practice.TwoPointerSlidingwindow.twoSequenceAlignment;

public class CompareVersions {
}
class SolutionCompareVersions {
    public int compareVersion(String v1, String v2) {
        int i = 0, j = 0, n1 = v1.length(), n2 = v2.length();

        while (i < n1 || j < n2) {
            long a = 0, b = 0;

            // parse next numeric chunk from v1
            while (i < n1 && v1.charAt(i) != '.') {
                a = a * 10 + (v1.charAt(i) - '0');
                // optional clamp if you want to avoid huge longs:
                if (a > Integer.MAX_VALUE) a = (long)Integer.MAX_VALUE + 1;
                i++;
            }

            // parse next numeric chunk from v2
            while (j < n2 && v2.charAt(j) != '.') {
                b = b * 10 + (v2.charAt(j) - '0');
                if (b > Integer.MAX_VALUE) b = (long)Integer.MAX_VALUE + 1;
                j++;
            }

            if (a != b) return a < b ? -1 : 1;

            // skip dots if present
            if (i < n1 && v1.charAt(i) == '.') i++;
            if (j < n2 && v2.charAt(j) == '.') j++;
        }
        return 0;
    }
}
