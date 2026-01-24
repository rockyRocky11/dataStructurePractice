package com.data.structures.practice.searchAlgorithm.problems;

public class FindMedianSorted {
}

//O(log(min(n1, n2)))
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1 = nums1.length, n2 = nums2.length;
        if (n1 > n2)
            return findMedianSortedArrays(nums2, nums1);

        int tot = n1 + n2;
        boolean isOdd = (tot % 2 == 1);
        int half = tot / 2;

        int l = 0, r = n1;
        while (true) {
            int i = (l + r) / 2; // right index of left part in nums1
            int j = half - i; // right index of left part in nums2

            //A[0 ... i-1] | A[i ...]
            int iL = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int iR = (i == n1) ? Integer.MAX_VALUE : nums1[i];
            int jL = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int jR = (j == n2) ? Integer.MAX_VALUE : nums2[j];

            if (iL <= jR && jL <= iR) {
                if (isOdd)
                    return Math.min(iR, jR);
                return (Math.max(iL, jL) + Math.min(iR, jR)) / 2.0; // ✅
            } else if (iL > jR) {
                r = i - 1;
            } else {
                l = i + 1;
            }
        }
    }
}

class SolutionFindMedianSorted {

   // Time: O(m + n) (full merge).

    //Space: O(m + n) (stores all elements).
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int i = 0;
        int n2 = nums2.length;
        int j = 0;
        int[] tempArray = new int[n1 + n2];
        int tempIndex = 0;
        while (i < n1 && j < n2) {
            tempArray[tempIndex++] = nums1[i] < nums2[j] ? nums1[i++] : nums2[j++];
        }
        while (i < n1 ) {
            tempArray[tempIndex++] =  nums1[i++];
        }

        while (j < n2 ) {
            tempArray[tempIndex++] =  nums2[j++];
        }
        // System.out.println(Arrays.toString(tempArray));
        int mid = tempIndex/2;
        if(tempIndex%2==0){
            return (double)(tempArray[mid]+tempArray[mid-1])/2;
        }else{
            return (double)tempArray[mid];
        }
    }
}

//(O(1) space, still O(m+n) time)
class SolutionConstantSpace {
    public double findMedianSortedArrays(int[] A, int[] B) {
        int m = A.length, n = B.length, total = m + n;
        int i = 0, j = 0;
        int prev = 0, curr = 0;                 // keep last two seen
        for (int k = 0; k <= total / 2; k++) {
            prev = curr;
            if (i < m && (j >= n || A[i] <= B[j])) curr = A[i++];
            else curr = B[j++];
        }
        if ((total & 1) == 1) return curr;      // odd
        return (prev + curr) / 2.0;             // even
    }
}



