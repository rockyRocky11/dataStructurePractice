package com.data.structures.practice.queue.problems;

import java.util.*;
public class ShortestSubArraySum {
}
class Solution {
    public int shortestSubarray(int[] nums, int k) {

        int n = nums.length;
        long[] preFix = new long[n + 1];
        int best = Integer.MAX_VALUE;

        for (int i = 1; i < n + 1; i++) {
            preFix[i] = preFix[i - 1] + nums[i - 1];
        }
        //System.out.println(Arrays.toString(preFix));

        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i <=n ; i++) {

            while (!dq.isEmpty() && preFix[i] - preFix[dq.peekFirst()] >= k) {
                best = Math.min(best, i - dq.pollFirst());
            }

            while (!dq.isEmpty() && preFix[i] <= preFix[dq.peekLast()] ) {
                dq.pollLast();
            }

            dq.addLast(i);
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}