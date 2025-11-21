package com.data.structures.practice.preFixSum;

public class ProductExceptSelf {
}

class SolutionConstantMemory {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] res = new int[n];

        //calculate prefix
        int preFix=1;
        for (int i = 0; i < n; i++) {
            res[i]=preFix;
            preFix*= nums[i];
        }
        //calculate prefix
        int suffFix=1;
        for (int i = n - 1; i >= 0; i--) {
            res[i]*=suffFix;
            suffFix*= nums[i] ;
        }

        return res;
    }
}
class SolutionMemo {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] preFix = new int[n];
        //Arrays.fill(preFix, 1);
        int[] suffFix = new int[n];
        //Arrays.fill(suffFix, 1);
        int[] res = new int[n];

        //calculate prefix
        preFix[0]=1;
        for (int i = 1; i < n; i++) {
            preFix[i] = nums[i - 1] * preFix[i - 1];
        }
        //calculate prefix
        suffFix[n-1]=1;
        for (int i = n - 2; i >= 0; i--) {
            suffFix[i] = nums[i + 1] * suffFix[i + 1];
        }
        // System.out.println(Arrays.toString(preFix));
        //System.out.println(Arrays.toString(suffFix));
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                res[i] = suffFix[i];
                continue;
            }
            res[i] = preFix[i] * suffFix[i];
        }
        return res;
    }
}