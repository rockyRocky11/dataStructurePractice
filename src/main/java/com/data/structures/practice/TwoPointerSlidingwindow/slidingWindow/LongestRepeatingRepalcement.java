package com.data.structures.practice.TwoPointerSlidingwindow.slidingWindow;

public class LongestRepeatingRepalcement {
}
class SolutionOptimzed {

    //Complexity: O(n) time, O(1) space (26 letters). Each char is added once and removed at most once.
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int best = 0;
        int[] freq = new int[26];
        int left = 0;
        int right = 0;
        int maxFreq = 0;
        while (right < n) {
            int idx = s.charAt(right) - 'A';
            maxFreq = Math.max(maxFreq, ++freq[idx]);
            //Why doesn’t maxFreq decrease when we move left? Is that safe?
            //The best you record is achievable at the moment you had that many repeats (when maxFreq was first reached), so you never over-report an impossible length.
            while ((right + 1 - left) - maxFreq > k) {
                int idx1 = s.charAt(left) - 'A';
                freq[idx1]--;
                left++;
            }
            best = Math.max(best, right + 1 - left);
            right++;
        }
        return best;
    }
}


class SolutionLongestRepeatingRepalcement {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int best = 0;

        for (char target = 'A'; target <= 'Z'; target++) {
            int left = 0, nonTarget = 0;
            for (int right = 0; right < n; right++) {
                if (s.charAt(right) != target) nonTarget++;

                while (nonTarget > k) {
                    if (s.charAt(left) != target) nonTarget--;
                    left++;
                }
                best = Math.max(best, right - left + 1);
            }
        }
        return best;
    }
}
