package com.data.structures.practice.TwoPointerSlidingwindow.partitionInPlace;

public class MoveZeros {
}
class SolutionMoveZeros {
    public void moveZeroes(int[] nums) {

        int n = nums.length;
        int i = 0, left = 0;
        while (i < n) {
            if (nums[i] != 0) {
                if (left != i)
                    swap(nums, left, i);
                left++;
            }
            i++;
        }

    }

    public void swap(int[] nums, int a, int b) {
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }
}