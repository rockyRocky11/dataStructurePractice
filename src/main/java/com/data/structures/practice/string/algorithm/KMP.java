package com.data.structures.practice.string.algorithm;

import java.util.Arrays;

public class KMP {
    public static void main(String[] args) {
        String p="ABABAB";
        String t = "ABABABC";
        System.out.println(StringMatch(p, t));
    }

    public static boolean StringMatch(String p , String  t){
        int m = p.length();
        int n = t.length();
        int[] lps = new int[m];

        //build lps table
        for(int i=1, len =0;i<m;){
            if(p.charAt(i) == p.charAt(len)){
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
            if(t.charAt(i)== p.charAt(j)) {
                i++;
                j++;
                if(j == m){
                    return true;
                }
            }else if(j>0){
                j = lps[j-1];
            }else{
                i++;
            }
        }
        return false;
    }
}
