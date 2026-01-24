package com.data.structures.practice.hashtable.problems;

import java.util.HashMap;
import java.util.Map;
public class NumPairsDivisibleBy60 {
}


class SolutionNumPairsDivisibleBy60 {
    public int numPairsDivisibleBy60(int[] time) {
        int count = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for (int t : time) {
            int rem = t % 60;
            int comp = (60-rem) % 60;
            count += map.getOrDefault(comp, 0);
            map.merge(rem, 1, Integer::sum);
        }
        //System.out.println(map);
        return count;
    }
}

class Solutionfreq{
    public int numPairsDivisibleBy60(int[] time) {
        int count = 0;
        int[] freq = new  int[60];
        for (int t : time) {
            int rem = t % 60;
            int comp = (60-rem) % 60;
            count += freq[comp];
            freq[rem]++;
        }
        return count;
    }
}