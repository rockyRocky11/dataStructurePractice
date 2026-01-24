package com.data.structures.practice.TwoPointerSlidingwindow;

public class LongestMountain {
}
class SolutionLongestMountain {
    public int longestMountain(int[] arr) {
        int n = arr.length;
        if (n < 3)
            return 0;
        int ans = 0;
        int i = 0;
        while (i + 1 < n) {
            if (i + 1 < n && arr[i] == arr[i + 1]) {
                i++;
                continue;
            }

            //ascent
            int asc = 0;
            while (i + 1 < n && arr[i] < arr[i + 1]) {
                asc++;
                i++;
            }

            //descent
            int desc = 0;
            while (i + 1 < n && arr[i] > arr[i + 1]) {
                desc++;
                i++;
            }

            if (desc > 0 && asc > 0) {
                ans = Math.max(ans, desc + asc + 1);
            }

        }
        return ans;
    }
}