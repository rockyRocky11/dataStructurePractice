package com.data.structures.practice.TwoPointerSlidingwindow;

public class PermutationString {
}
class SolutionPermutationString {
    public boolean checkInclusion(String s1, String s2) {
        int[] need = new int[26];
        int[] win = new int[26];
        int kind = 0;
        int match = 0;
        int m= s1.length();
        int n = s2.length();

        for(char a: s1.toCharArray()){
            need[a-'a']++;//counting array logic
        }

        for(int i=0;i<26;i++){
            if(need[i]>0)kind++;//no of unique charc
        }

        for(int l=0,r=0;r<n;r++){
            char ch = s2.charAt(r);
            int idx = ch-'a';

            if(++win[idx]== need[idx])match++;

            //Window length passed, move the windlow from left
            if(r-l+1>m){
                char lc = s2.charAt(l);
                int out = lc-'a';
                if(need[out]>0 && win[out]== need[out])match--;
                --win[out];
                l++;
            }
            if(r-l+1 == m && match ==kind)return true;
        }
        return false;
    }
}
