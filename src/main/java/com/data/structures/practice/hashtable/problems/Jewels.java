package com.data.structures.practice.hashtable.problems;

import java.util.*;
public class Jewels {
}
class SolutionJewels {

    //Total: O(J + S)
    public int numJewelsInStones(String jewels, String stones) {
        Set<Character> set = new HashSet<>();
        //toCharArray() copies the string. Iterate with charAt(i) to save a pass and memory churn.
        for(char c: jewels.toCharArray()){
            set.add(c);
        }
        int ans=0;
        for(char c: stones.toCharArray()){
            if(set.contains(c))ans++;
        }
        return ans;
    }

    public int numJewelsInStonesBetter(String jewels, String stones) {
        boolean[] isJewel = new boolean[128]; // or 256 if you prefer
        for (int i = 0; i < jewels.length(); i++) isJewel[jewels.charAt(i)] = true;
        int ans = 0;
        for (int i = 0; i < stones.length(); i++) if (isJewel[stones.charAt(i)]) ans++;
        return ans;
    }
}