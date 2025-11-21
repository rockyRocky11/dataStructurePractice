package com.data.structures.practice.stack.problems;

import java.util.ArrayDeque;

public class LargestRectangle {
}

class SolutionMonotincIncreasingTsack {

    public int largestRectangleArea(int[] heights) {
        int ans = Integer.MIN_VALUE;
        int n = heights.length;
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i <=n; i++) {//<= n because we want to flush the stack at the end
            int next = i==n?0:heights[i];
            while (!stack.isEmpty() && heights[stack.peek()] >= next) {
                int h = heights[stack.pop()];
                // System.out.print( h);
                int leftIndex = stack.isEmpty()?-1:stack.peek();//area is calculated with the next element lefftin the stack
                int w = i-1-leftIndex;//(i-1--> right side start index) --> -(leftIndex) will become 1 when stack is empty, when stack becomes this is the smallest height
                ans = Math.max(ans, w * h);
                // System.out.print(" "  +w * h);
                // System.out.println();

            }
            stack.push(i);
        }

        return ans;
    }

}

//n^2
class SolutionLargestRectangleBruteForce {
    int ans;
    int n;

    public int largestRectangleArea(int[] heights) {
        ans = Integer.MIN_VALUE;
        n = heights.length;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, heights[i]);
            helper(i, heights);
        }
        return ans;
    }

    public void helper(int start, int[] heights) {
        int j = start + 1;
        int min = heights[start];
        int noOfBar = 1;
        while (j < n) {
            if (heights[start] == 0)
                break;
            noOfBar++;
            min = Math.min(min, heights[j]);

            int area = noOfBar * min;
            // System.out.println(min+" "+area);
            ans = Math.max(ans, area);
            j++;
        }
        j = start - 1;
        while (j >= 0) {
            if (heights[start] == 0)
                break;
            noOfBar++;
            min = Math.min(min, heights[j]);

            int area = noOfBar * min;
            //  System.out.println(min+" "+area);
            ans = Math.max(ans, area);
            j--;
        }
    }
}
