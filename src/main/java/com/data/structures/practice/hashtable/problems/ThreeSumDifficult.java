package com.data.structures.practice.hashtable.problems;

public class ThreeSumDifficult {
}
//Time O(n²)
class Solution {
    public int threeSumMulti(int[] arr, int target) {
        int MOD = 1000000007;
        long res = 0;
        int[] freq = new int[101];//as per input constraint

        for (int n : arr) {
            int need = target - n;
            for (int x = 0; x <= 100; x++) {
                int y = need - x;
                if (y >= 0 && y <= 100 && freq[y] > 0 && freq[x] > 0) {//both arr[i] and arr[j] are seen this makes sure i<j<k
                    //we are using conbination formula
                    if (x == y) {
                        //mathematical way of counting combinations of 2 identical elements (called “n choose 2”).
                        //Formula--> Number of pairs=(2cnt[x]​)=2cnt[x]×(cnt[x]−1)​
                        res = (res + (long) freq[x] * (freq[x] - 1) / 2) % MOD;
                    } else if (x > y) {//to double counting --> x = 2, y = 5 pair one and x = 5, y = 2 pair, we just picked one pair, it works either way x>y or y>x
                        //Combination formula for differnt -->cnt[x] × cnt[y]
                        res = (res + (long) freq[x] * freq[y]) % MOD;
                    }
                }
            }
            freq[n]++;
        }

        return (int) (res % MOD);
    }
}