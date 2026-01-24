package com.data.structures.practice.string.problems;

public class RotateString {
}

/*3. Time & space complexity

Let n = s.length() = goal.length().

        Building s1 = s + s: O(n)

Building LPS for goal: O(n)

KMP search for goal in s1 (length = 2n): O(2n) = O(n)

So overall:

Time: O(n)

Space: O(n) for the LPS array (and O(n) for s1 string, which is required by the “s+s” trick anyway).*/
class SolutionRotateString {
    int n;
    int n1;
    public boolean rotateString(String s, String goal) {
        //abcdeabcde
        n = goal.length();
        if(n != s.length())return false;
        if (n == 0) return true;
        String s1 = s+s;
        n1= s1.length();
        int[] lps = new int[n];
        buildLps(goal, lps);

        //find pattern
        for(int i=0,j=0;i<n1;){
            if(s1.charAt(i) == goal.charAt(j)){
                i++;
                j++;
                if(j == n){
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

    public void buildLps(String s, int[] lps){
        lps[0]=0;
        for(int i=1,len=0;i<n;){
            if(s.charAt(i) == s.charAt(len)){
                lps[i++]=++len;
            }else if(len>0){
                len = lps[len-1];
            }else{
                i++;
            }
        }

    }
}