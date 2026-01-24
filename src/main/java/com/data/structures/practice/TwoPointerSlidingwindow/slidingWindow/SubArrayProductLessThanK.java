package com.data.structures.practice.TwoPointerSlidingwindow.slidingWindow;

public class SubArrayProductLessThanK {
}

class SolutionSubArrayProductLessThanK {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k == 0)
            return 0;
        int n = nums.length;
        int right = 0;
        int left = 0;
        int ans = 0;
        int p = 1;
        while (right < n) {

            p *= nums[right];
            while (p >= k && left <= right) {
                p /= nums[left];
                left++;
            }
            ans += right - left + 1;
            right++;
        }
        return ans;
    }
}