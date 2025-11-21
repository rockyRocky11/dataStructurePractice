package com.data.structures.practice.stack.problems;

import java.util.ArrayDeque;
import java.util.Arrays;

public class NextGreaterElements {
}
class Solution {
    //Optimal approach (Monotonic stack, O(n))
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        Arrays.fill(res, -1);// fill with default -1
        // Run  the loop twice
        ArrayDeque<Integer> stack = new ArrayDeque<>();//to stack the indexes
        for (int i = 0; i < 2 * n; i++) {
            int idx = i % n;// for circular array
            while (!stack.isEmpty() && nums[stack.peek()] < nums[idx]) {//decreasing monotonic stack
                res[stack.pop()] = nums[idx];
            }
            if (i < n)
                stack.push(idx);//only add into stack during 1st loop
        }
        return res;
    }
}