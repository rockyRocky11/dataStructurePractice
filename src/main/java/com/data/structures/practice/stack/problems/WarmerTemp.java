package com.data.structures.practice.stack.problems;

import java.util.ArrayDeque;

public class WarmerTemp {
}

//O(2*n)
class SolutionWarmerTemp {
    public int[] dailyTemperatures(int[] temperatures) {

        int n = temperatures.length;
        int[] res = new int[n];
        ArrayDeque<Integer> stack = new ArrayDeque<>();//to stack the temperatures in a order
        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && temperatures[stack.peek()]<temperatures[i]){
                int idx = stack.pop();
                res[idx]=i-idx;
            }
            stack.push(i);
        }
        return res;
    }
}