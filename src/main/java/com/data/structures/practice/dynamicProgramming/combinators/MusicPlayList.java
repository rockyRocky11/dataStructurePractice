package com.data.structures.practice.dynamicProgramming.combinators;

public class MusicPlayList {
}


class SolutionTabulation {

    long MOD = 1_000_000_007;
    public int numMusicPlaylists(int n, int goal, int k) {
        long[][] dp = new long[goal+1][n+1];
        dp[0][0]=1;//base case
        for(int i=1;i<=goal;i++){
            for(int j=1;j<=Math.min(i, n);j++){
                dp[i][j] = (dp[i][j]+(n-(j-1))*dp[i-1][j-1])%MOD;

                if(j>k){
                    dp[i][j] = (dp[i][j]+(j-k)*dp[i-1][j])%MOD;
                }
            }
        }
        return (int)(dp[goal][n]%MOD);
    }
}