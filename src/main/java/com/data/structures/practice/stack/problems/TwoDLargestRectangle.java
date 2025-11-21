package com.data.structures.practice.stack.problems;

import java.util.*;

public class TwoDLargestRectangle {
    public static void main(String[] args) {
        char[][] matrix ={{'1','0','1','0','0'},{'1','0','1','1','1'},{'1','1','1','1','1'},{'1','0','0','1','0'}};
        //char[][] matrix = {{'0', '1'}, {'1', '0'}};
        SolutionTwoDLargestRectangle twoDLargestRectangle = new SolutionTwoDLargestRectangle();
        System.out.println(twoDLargestRectangle.maximalRectangle(matrix));
    }
}

class SolutionTwoDLargestRectangle {
    public int maximalRectangle(char[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;
        int[] heights = new int[n];
        int res = Integer.MIN_VALUE;
        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n ; j++) {
                heights[j]=(matrix[i][j] == '1') ? heights[j] + 1 : 0;
            }
            res = Math.max(res, largestArea(heights));
        }
        return res;
    }

    public int largestArea(int[] heights) {
        int n = heights.length;
        int res = Integer.MIN_VALUE;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n + 1; i++) {
            //System.out.println(heights[i]);
            int next = i == n ? 0 : heights[i];
            while (!stack.isEmpty() && heights[stack.peek()] >= next) {
                int h = heights[stack.pop()];
                int leftIndex = stack.isEmpty() ? -1 : stack.peek();
                int w = i - 1 - leftIndex;
                res = Math.max(res, w * h);
            }
            stack.push(i);
        }
        return res;
    }

}