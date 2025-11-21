package com.data.structures.practice.TwoPointerSlidingwindow;

public class BinaryNumSubarraysWithSum {
}
class SolutionBinaryNumSubarraysWithSum {
    public int numSubarraysWithSum(int[] nums, int goal) {
        //This is a SET Formula
        //exactlyK=atMost(K)−atMost(K−1)
        return atMost(nums, goal) - atMost(nums, goal - 1);
    }

    public int atMost(int[] nums, int k) {
        if (k < 0)
            return 0;
        int n = nums.length;
        int l = 0;
        int r = 0;
        int res = 0;
        int have = 0;
        while (r < n) {

            have += nums[r];

            while (have > k) {

                have -= nums[l];

                l++;
            }
            //We take the subArray count even if this is zero odd that satisfies the condition of atmostK
            //[1, 2, 3] ==> 2-0+1 ==> 3 sub array here
            res += r - l + 1;
            r++;
        }
        return res;
    }
}