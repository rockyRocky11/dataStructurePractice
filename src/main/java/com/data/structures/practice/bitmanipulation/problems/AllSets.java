package com.data.structures.practice.bitmanipulation.problems;

public class AllSets {
}

class Solution {
    public int smallestNumber(int n) {
        //all sets means all 1's in binary
        //(2^x)-1 --> always give all 1's

        int x=1;
        while((1<<x)-1<n){
            //1<<2 is same as 2^x
            //when you minus 1 from 2^x you get all 1's
            x++;
        }
        return (1 <<x)-1;
    }
}