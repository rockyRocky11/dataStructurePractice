package com.data.structures.practice.dynamicProgramming.subsequence;

import java.util.Arrays;

public class MinStepsToMakePalindrome {
}
class SolutionRec {
    public int minInsertions(String s) {
        char[] ch = s.toCharArray();
        int n= s.length();
        int[][]  memo = new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(memo[i], -1);
        }
        return rec(ch, 0, n-1, memo);
    }

    public int rec(char[] ch, int i, int j, int[][]  memo){
        if(i>j){
            return 0;
        }
        if(memo[i][j]!=-1)return memo[i][j];
        int tot=0;
        if(ch[i]==ch[j]){
            tot+=rec(ch, i+1, j-1, memo);
        }else{
            int l =rec(ch, i, j-1, memo)+1;
            int r=rec(ch, i+1, j, memo)+1;
            tot+=Math.min(l, r);
        }
        memo[i][j]=tot;
        return tot;
    }
}