package com.data.structures.practice.dynamicProgramming.linear;

import java.util.Arrays;

public class FrogJump {
}

class SolutionFrogJump {
    int[] dp;

    public int frogJump(int[] heights, int k) {
        int len = heights.length;
        dp = new int[len];
        Arrays.fill(dp, -1);
        return rec(len - 1, heights, k);
    }

    public int rec(int n, int[] heights, int k) {
        if (n == 0) return 0;
        if (dp[n] != -1) return dp[n];
        int minn = Integer.MAX_VALUE;
        for (int i = 1; i <= k; i++) {
            if (n - i < 0) continue;
            minn = Math.min(minn, rec(n - i, heights, k) + Math.abs(heights[n] - heights[n - i]));
        }
        dp[n] = minn;
        return minn;
    }
}