package com.data.structures.practice.dynamicProgramming.linear;

import java.util.Arrays;

public class FrogJumpWithK {
    public static void main(String[] args) {
        int[] in = new int[]{10, 5, 20, 0, 15};
        SolutionFrogJumpWithK solutionFrogJumpWithK = new SolutionFrogJumpWithK();
        System.out.println(solutionFrogJumpWithK.frogJump(in, 2));
    }
}

class SolutionFrogJumpWithK {
    int[] dp;

    public int frogJump(int[] heights, int k) {
        int len = heights.length;
        dp = new int[len];
        //Arrays.fill(dp, -1);
        //return rec(len-1, heights, k);
        for (int i = 1; i < len; i++) {
            int minn = Integer.MAX_VALUE;
            for (int j = 1; j <= k; j++) {
                if ((i - j) >= 0) {
                    minn = Math.min(minn, dp[i - j] + Math.abs(heights[i] - heights[i - j]));
                }
            }
            if (minn != Integer.MAX_VALUE)
                dp[i] = minn;
        }
        System.out.println(Arrays.toString(dp));
        return dp[len - 1];
    }

}