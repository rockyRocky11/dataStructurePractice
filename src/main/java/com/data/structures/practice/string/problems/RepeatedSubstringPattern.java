package com.data.structures.practice.string.problems;

public class RepeatedSubstringPattern {
}
class SolutionKMP {
    public boolean repeatedSubstringPattern(String s) {

        int m  = s.length();
        int[] lps = new int[m];
        for(int i=1, len=0;i<m;){
            if(s.charAt(i) == s.charAt(len)){
                lps[i++]=++len;
            }else if(len>0){
                len = lps[len-1];
            }else{
                lps[i++]=0;
            }
        }
        //System.out.println(Arrays.toString(lps));
        if(lps[m-1]>0 && (m% (m-lps[m-1]))==0)return true;
        return false;
    }
}
class SolutionBruteForce {
    public boolean repeatedSubstringPattern(String s) {

        int m  = s.length();
        for(int  i=0;i<m/2;i++){
            String temp = s.substring(0,i+1);
            //System.out.println(temp);
            int j= temp.length();
            while(j<m){
                //System.out.println(j);
                if(s.indexOf(temp, j) != j)break;
                j+=temp.length();
            }
            if(j==m)return true;
            //System.out.println(j);
        }
        return false;
    }
}