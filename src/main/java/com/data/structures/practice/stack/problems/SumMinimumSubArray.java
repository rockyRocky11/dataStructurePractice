package com.data.structures.practice.stack.problems;

import java.util.*;
public class SumMinimumSubArray {
}
class SolutionSumMinimumSubArray {
    public int sumSubarrayMins(int[] arr) {

        int n = arr.length;
        final int MOD = 1_000_000_007;
        long ans = 0;
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i <= n; i++) {
            int next = i == n ? 0 : arr[i];
            while (!dq.isEmpty() && arr[dq.peek()] > next) {
                int idx = dq.poll();
                long curr = arr[idx];

                int leftIndex = dq.isEmpty() ? idx + 1 : idx - dq.peek();
                int rightIndex = i - idx;
                //number of possible subarray
                System.out.println(leftIndex + " " + rightIndex);
                long cont = curr * leftIndex * rightIndex;
                ans = (ans + cont) % MOD;

            }
            dq.push(i);
        }
        return (int) ans;
    }
}

// 3 + 1 + 1 + 2 + 1 + 1 + 4 + 1 + 1 + 2

// 3 + 4 + 2 + 2 + 1 + 1 + 1 + 1 + 1 + 1

// 3 + 1 + 4 + 2 + 2 +

// 11 + 81 + 94 + 43 + 43 + 11 + 11 + 11 + 43 + 3 +
