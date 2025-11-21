package com.data.structures.practice.TwoPointerSlidingwindow.slidingWindow;

public class LongestOnes {
}
class SolutionLongestOnes {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int zeros=0;
        int ans=0;
        int left=0;
        for(int right=0;right<n;right++){
            if(nums[right]==0)zeros++;
            while(zeros>k){
                if(nums[left]==0)zeros--;
                left++;
            }
            ans=Math.max(ans, right+1-left);
        }
        return ans;
    }
}