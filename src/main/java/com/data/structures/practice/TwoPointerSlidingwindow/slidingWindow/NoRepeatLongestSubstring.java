package com.data.structures.practice.TwoPointerSlidingwindow.slidingWindow;

public class NoRepeatLongestSubstring {
}
class Solution {

    /*⏱️ Complexity

    Time: O(n) — each character visited once.

    Space: O(256) constant → O(1).*/
    /*
    ⚠️ Pitfalls / Improvements

    If s can contain Unicode characters → replace int[256] with Map<Character, Integer>.*/
    public int lengthOfLongestSubstring(String s) {

        int start = 0;
        int end = 0;
        int ans = 0;
        int[] map = new int[256];
        while (end < s.length()) {
            //The >= start condition ensures that the previous duplicate is inside the current window.
            //If it’s before start, we ignore it — correct behavior.
            if (map[s.charAt(end)] >= start) {
                start = map[s.charAt(end)];//this automatically move the start next index of the occurrence
            }
            map[s.charAt(end)] = end+1;//we store the next index, because when we encounter duplicates start = map[s.charAt(end)]; move the start to next element

            end++;
            ans = Math.max(ans, end - start);
        }
        return ans;
    }
}