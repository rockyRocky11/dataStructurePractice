package com.data.structures.practice.hashtable.problems;

import java.util.*;
public class CanReOrderDouble {
}
class SolutionCanReOrderDouble {
    public boolean canReorderDoubled(int[] arr) {

        // We can calculate the number of smaller and numer of larger frequency count ahead
        Map<Integer, Integer> map = new HashMap<>();
        for (int n : arr) {
            map.merge(n, 1, Integer::sum);
        }

        //We should sort the values so all smaller values on one half and larger(N*2) will be on the other side
        List<Integer> list = new ArrayList<>(map.keySet());
        Collections.sort(list, (a, b) -> Integer.compare(Math.abs(a), Math.abs(b)));
        int res = 0;
        for (int n : list) {
            if (n == 0)
                continue;
            int want = map.get(n);
            int have = map.getOrDefault(n * 2, 0);
            //If the freq count of the smaller and the larger does match return false
            if (want > have) {
                return false;
            }
            //Better not to set the larger to zero because it might be smaller to some other larger
            map.put(n * 2, have - want);
            //Set the smaller to zero
            map.put(n, 0);
        }
        return true;
    }
}