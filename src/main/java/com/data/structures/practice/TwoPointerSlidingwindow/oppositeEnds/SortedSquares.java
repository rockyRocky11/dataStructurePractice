package com.data.structures.practice.TwoPointerSlidingwindow.oppositeEnds;

public class SortedSquares {
}
class SolutionSortedSquares {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length, l = 0, r = n - 1, w = n - 1;
        int[] res = new int[n];
        while (l <= r) {
            int left = nums[l], right = nums[r];
            if (Math.abs(left) >= Math.abs(right)) {
                res[w--] = left * left;   // safe for |left|≤1e4
                l++;
            } else {
                res[w--] = right * right;
                r--;
            }
        }
        return res;
    }
}
