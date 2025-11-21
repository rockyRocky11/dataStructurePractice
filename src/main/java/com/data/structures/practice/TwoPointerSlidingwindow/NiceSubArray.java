package com.data.structures.practice.TwoPointerSlidingwindow;

public class NiceSubArray {
}
class SolutionNiceSubArray {
    /*Complexity

    Time: O(n)

    Space: O(1)*/
    public int numberOfSubArrays(int[] nums, int k) {
        //This is a SET Formula
        //exactlyK=atMost(K)−atMost(K−1)
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    public int atMost(int[] nums, int k) {
        int n = nums.length;
        int l = 0;
        int r = 0;
        int res = 0;
        int have = 0;
        while (r < n) {
            if (nums[r] % 2 == 1)
                have++;

            while (have > k) {

                if (nums[l] % 2 == 1) {
                    have--;
                }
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