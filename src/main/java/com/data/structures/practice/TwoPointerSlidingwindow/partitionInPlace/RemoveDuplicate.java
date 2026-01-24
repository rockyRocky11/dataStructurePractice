package com.data.structures.practice.TwoPointerSlidingwindow.partitionInPlace;

public class RemoveDuplicate {
}
class SolutionRemoveDuplicate {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int write = 1;  // next place to write a new unique value
        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[read - 1]) {
                nums[write++] = nums[read];
            }
        }
        return write;
    }
}
