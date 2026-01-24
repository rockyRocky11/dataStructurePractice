package com.data.structures.practice.TwoPointerSlidingwindow;

public class RemoveShortestSubArray {
}

class SolutionRemoveShortestSubArray {
    public int findLengthOfShortestSubarray(int[] arr) {
        int n = arr.length;
        int ans = n;

        int prefix = 1;
        int pIdx = 0;
        while (pIdx + 1 < n && arr[pIdx] <= arr[pIdx + 1]) {
            prefix++;
            pIdx++;
        }
        if (pIdx + 1 == n)
            return 0;

        //System.out.println(pIdx + " " + prefix);

        int suffix = 1;
        for (int i = pIdx + 1; i < n; i++) {
            //System.out.println(  i+" suff " + arr[i]);
            suffix = 1;
            while (i + 1 < n && arr[i] <= arr[i + 1]) {
                suffix++;
                i++;
            }
        }

        if (prefix == 0)
            return n - suffix;
        if (suffix == 0)
            return n - prefix;

        int sIdx = n - suffix;
        //System.out.println(sIdx + " " + suffix);

        ans = Math.min(n - pIdx - 1, sIdx);
        int i=0;
        int j = sIdx;
        while (i <= pIdx && j < n) {
            if(arr[i]<=arr[j]){
                ans = Math.min(ans, j-i-1);
                i++;
            }else{
                j++;
            }
        }

        return ans;
    }

}