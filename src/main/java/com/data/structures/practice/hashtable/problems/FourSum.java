package com.data.structures.practice.hashtable.problems;

import  java.util.*;
public class FourSum {
}
class SolutionFourSum {

    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        int res = 0;
        int n = nums1.length;
        Map<Integer, Integer> abCount = new HashMap<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                abCount.merge(-(nums1[i]+nums2[j]), 1, Integer::sum);
            }
        }

        for (int k = 0; k < n; k++) {
            for (int l = 0; l < n; l++) {
                res += abCount.getOrDefault(nums3[k] + nums4[l], 0);
            }
        }
        return res;
    }
}