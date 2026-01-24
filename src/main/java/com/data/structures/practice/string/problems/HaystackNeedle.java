package com.data.structures.practice.string.problems;

import java.util.Arrays;

public class HaystackNeedle {
}
class Solution {

    public int strStr(String haystack, String needle) {
        if(haystack.contains(needle))return haystack.indexOf(needle);
        return -1;
    }
    //KMP
    public int strStrKMP(String haystack, String needle) {
        int m = needle.length();
        int n = haystack.length();
        int[] lps = new int[m];

        //build lps table
        for(int i=1, len =0;i<m;){
            if(needle.charAt(i) == needle.charAt(len)){
                lps[i++]=++len;
            }else if(len>0){
                len = lps[len-1];
            }else{
                lps[i++]=0;
            }
        }
        System.out.println(Arrays.toString(lps));
        //String search
        int i=0, j=0;
        while(i<n){
            if(haystack.charAt(i)== needle.charAt(j)) {
                i++;
                j++;
                if(j == m){
                    return i-m;
                }
            }else if(j>0){
                j = lps[j-1];
            }else{
                i++;
            }
        }
        return -1;
    }
}