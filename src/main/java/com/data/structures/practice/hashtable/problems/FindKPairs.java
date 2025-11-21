package com.data.structures.practice.hashtable.problems;


import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FindKPairs {
}
class SolutionFindKPairs {
    public int findPairs(int[] nums, int k) {
        Map<Integer, Boolean> have = new HashMap<>();
        int res = 0;
        for (int n : nums) {
            int diff = n - k;
            int diff1 = n + k;
            if (have.containsKey(n)) {
                if (k == 0 && !have.get(n)) {
                    System.out.println(have);
                    res++;
                    have.put(n, true);
                }
            } else {
                if (have.containsKey(diff1)) {
                    res++;
                }

                if (have.containsKey(diff)) {
                    res++;
                }
                have.put(n, false);

            }
        }
        return res;
    }
}

/*
O(n) on average
Each number is processed once.
All Set and HashSet operations (contains, add) are O(1) on average,
so total time ≈ n * O(1) → O(n).

However, in the worst case (e.g., many hash collisions),
HashSet operations degrade to O(n) each, giving O(n²) total —
but in practice (and per LeetCode constraints), it’s treated as O(n).*/

class SolutionKeyConcatenation {
    public int findPairs(int[] nums, int k) {
        Set<String> visited = new HashSet<>();
        Set<Integer> have = new HashSet<>();
        int res = 0;
        for (int n : nums) {
            int diff = n - k;
            int diff1 = n + k;
            String key1 = Math.min(n, diff)+"," + Math.max(n, diff);
            String key2 = Math.min(n, diff1)+"," + Math.max(n, diff1);
            // System.out.println(diff + " " + diff1 + " " + key1 + " " + key2 + " " + key21 + " " + key22);
            if ((have.contains(diff) && !visited.contains(key1) )) {
                //System.out.println("mat");
                res++;
                visited.add(key1);
            }
            if ((have.contains(diff1) && !visited.contains(key2) )) {
                // System.out.println("mat");
                res++;

                visited.add(key2);
            }
            have.add(n);
        }
        return res;
    }
}