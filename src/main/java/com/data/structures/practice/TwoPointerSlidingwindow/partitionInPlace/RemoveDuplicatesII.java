package com.data.structures.practice.TwoPointerSlidingwindow.partitionInPlace;

public class RemoveDuplicatesII {
}
class SolutionRemoveDuplicatesII {
    public int removeDuplicates(int[] nums) {
        int write = 1;
        int writeCount = 1;
        for (int read = 1; read < nums.length; read++) {
            //System.out.print(read+ " "+ " "+write+" "+writeCount+" " +prev+" "+nums[read]+" ");
            if (nums[read] == nums[read - 1]) {
                if (writeCount < 2) {
                    writeCount++;
                    nums[write++] = nums[read];
                }
            } else {
                nums[write++] = nums[read];
                writeCount = 1;
            }
            // System.out.print(Arrays.toString(nums));
            //System.out.println();
        }
        return write;
    }
}