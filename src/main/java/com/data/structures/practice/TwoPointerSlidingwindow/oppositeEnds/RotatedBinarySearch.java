package com.data.structures.practice.TwoPointerSlidingwindow.oppositeEnds;

public class RotatedBinarySearch {
}
class SolutionRotatedBinarySearch {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int low = 0;
        int high = n - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (nums[mid] == target)
                return mid;
            if (nums[low] <= nums[mid]) {//left is sorted half
                if (nums[low] <= target && target <= nums[mid]) {// is the low<= target <=mid
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {// right half is sorted
                if (target <= nums[high] && nums[mid] <= target) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return -1;
    }
}