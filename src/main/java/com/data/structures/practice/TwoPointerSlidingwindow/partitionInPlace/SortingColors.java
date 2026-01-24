package com.data.structures.practice.TwoPointerSlidingwindow.partitionInPlace;

public class SortingColors {
}
class Solution {
    public void sortColors(int[] nums) {

        int n = nums.length;
        int right = n - 1, left = 0, i = 0;
        while (i <= right) {

            if (nums[i] == 0) {
                swap(nums, left++, i++);
            }else if (nums[i] == 2) {
                swap(nums, right--, i);
            }else{
                i++;
            }
            //System.out.println(Arrays.toString(nums));
        }

    }

    public void swap(int[] nums, int a, int b){
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] =temp;
    }
}
class SolutionCouting {
    public void sortColors(int[] nums) {

        int n = nums.length;
        int zeros = 0, ones = 0, twos=0;
        for(int i: nums){
            if(i==0)zeros++;
            if(i==1)ones++;
            if(i==2)twos++;
        }
        for(int i=0;i<n;i++){
            if(zeros>0){
                nums[i]=0;
                zeros--;
            }else if(ones>0){
                nums[i]=1;
                ones--;
            }else{
                nums[i]=2;
                twos--;
            }
        }
    }
}