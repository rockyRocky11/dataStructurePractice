package com.data.structures.practice.stack.problems;

import java.util.*;
public class SumMinMaxRangeSubArray {
}
class SolutionSumMinMaxRangeSubArray {
    public long subArrayRanges(int[] nums) {

        int n = nums.length;
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        long ans =0;
        //Find sum of minimum in sub array
        for(int i=0;i<=n;i++){
            int next = i == n? Integer.MIN_VALUE: nums[i];
            //>= need equal check  otherwise u double count
            //[4,2,3,4,1] here (4, 1) is counted twice
            while(!dq.isEmpty() && nums[dq.peek()]>=next){
                int idx = dq.poll();
                long curr = nums[idx];
                int left = dq.isEmpty()?idx+1: idx-dq.peek();
                int right = i-idx;
                // System.out.println(curr+" "+left + " " + right);
                long cont = (long)(curr*(left*right));
                ans=(long)ans-cont;
            }
            dq.push(i);
        }
        // System.out.println(ans);
        dq.clear();
        //Find sum of max in sub array
        for(int i=0;i<=n;i++){
            int next = i == n? Integer.MAX_VALUE: nums[i];
            while(!dq.isEmpty() && nums[dq.peek()]<=next){
                int idx = dq.poll();
                long curr = nums[idx];
                int left = dq.isEmpty()?idx+1: idx-dq.peek();
                int right = i-idx;
                long cont = (long)(curr*(left*right));
                ans=(long)ans+cont;
            }
            dq.push(i);
        }
        //System.out.println(ans);
        return ans;
    }
}

// (4 - (-2)) + (4 - (-3)) + (4 - (-3)) + (4 - (-3)) + ((-2)- (-3)) + (4 -(-3)) + (4 -(-3))+ (4 - (-3)) + (4 - (-3)) + (4-1)

//6 + 7 + 7 + 7 + 1 + 7 + 7+ 7 + 7+ 3

// 59


