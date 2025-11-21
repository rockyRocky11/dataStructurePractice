package com.data.structures.practice.TwoPointerSlidingwindow.oppositeEnds;

public class TwoSumSorted {
}
class SolutionTwoSumSorted {
    public int[] twoSum(int[] numbers, int target) {

        int n = numbers.length;
        int l = 0;
        int r = n - 1;
        while (l < r) {
            int a = numbers[l];
            int b = numbers[r];
            int result = a + b;
            if (result == target)
                return new int[] { l + 1, r + 1 };

            if (a + b < target) {
                l++;
            } else {
                r--;
            }

        }
        return new int[] { -1, -1 };
    }
}