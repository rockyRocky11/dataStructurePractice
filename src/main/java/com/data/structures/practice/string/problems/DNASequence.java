package com.data.structures.practice.string.problems;

import java.util.*;
public class DNASequence {
}
class SolutionDNASequence {
    public List<String> findRepeatedDnaSequences(String s) {

        Set<String> map = new HashSet<>();
        Set<String> res = new HashSet<>();
        int l = 0, r = 10;
        int n = s.length();
        if(n<10)return new ArrayList<>();
        while (r <= n) {
            String temp = s.substring(l, r);
            if (map.contains(temp) && !res.contains(temp)) {
                res.add(temp);
            } else {
                map.add(temp);
            }
            l++;
            r++;
        }
        return new ArrayList<>(res);
    }
}