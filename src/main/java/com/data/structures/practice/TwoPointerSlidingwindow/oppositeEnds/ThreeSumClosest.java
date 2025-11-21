package com.data.structures.practice.TwoPointerSlidingwindow.oppositeEnds;

import java.util.Arrays;

public class ThreeSumClosest {
}
class Solution {
    public int threeSumClosest(int[] nums, int target) {

        Arrays.sort(nums);
        int n = nums.length;
        if (n < 3)
            return -1;
        int minn = Integer.MAX_VALUE;
        int bestSum = nums[0] + nums[1] + nums[2];
        //distance between the current 3-sum and the target, not whether it’s above or below.
        int bestDiff = Math.abs(bestSum - target);
        for (int i = 0; i < n - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1])
                continue;
            int l = i + 1;
            int r = n - 1;
            while (l < r) {
                int a = nums[l];
                int b = nums[r];
                int currSum = nums[i] + a + b;
                //distance between the current 3-sum and the target, not whether it’s above or below.
                int currDiff = Math.abs(currSum- target);
                if (currDiff < bestDiff) {
                    bestDiff = currDiff;
                    bestSum = currSum;
                    if (bestSum == target)
                        return bestSum;

                } else if (currSum < target) {
                    l++;
                } else {
                    r--;
                }

            }

        }
        return bestSum;
    }
}