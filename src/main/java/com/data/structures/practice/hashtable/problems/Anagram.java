package com.data.structures.practice.hashtable.problems;

import java.util.HashMap;
import java.util.Map;

public class Anagram {
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer> freq = new HashMap<>();
        for (char ch : s.toCharArray()) freq.merge(ch, 1, Integer::sum);
        for (char ch : t.toCharArray()) {
            freq.merge(ch, -1, Integer::sum);
            if (freq.get(ch) == 0) freq.remove(ch);
        }
        return freq.isEmpty();

    }

    public boolean isAnagramArray(String s, String t) {
        int sLen=s.length();
        int tLen =t.length();
        if(sLen != tLen){
            return false;
        }

        int[] c = new int[26];
        for (char a : s.toCharArray()) {
            c[a-'a']++;
        }
        for(char a :t.toCharArray()){
            if(c[a-'a']== 0)return false;
            c[a-'a']--;
        }
        for(int i=0;i<26;i++){
            if(c[i]!=0)return false;
        }
        //if(sLen>0)return false;
        return true;

    }

}
