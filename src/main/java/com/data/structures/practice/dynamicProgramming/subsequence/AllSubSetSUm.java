package com.data.structures.practice.dynamicProgramming.subsequence;

import java.util.ArrayList;
import java.util.List;

public class AllSubSetSUm {
    public static void main(String[] args) {
        int[] in = new int[]{3, 9, 7, 3};
        buildBuckets(in);
    }

    private static List<Integer>[] buildBuckets(int[] arr) {
        int n = arr.length;

        List<Integer>[] bucket = new ArrayList[n + 1];
        for (int i = 0; i <= n; i++) {
            bucket[i] = new ArrayList<>();
        }

        // base case: corresponds to root (sum=0, count=0)
        bucket[0].add(0);

        for (int num : arr) {                // recursion depth
            for (int c = n - 1; c >= 0; c--) { // backward to avoid reuse
                for (int sum : bucket[c]) {   // existing nodes at this level
                    bucket[c + 1].add(sum + num); // "take" branch
                }
            }
        }

        return bucket;
    }

}
