package com.data.structures.practice.sorting.problems.countingSort;

public class SortingColors {
}
class Solution {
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