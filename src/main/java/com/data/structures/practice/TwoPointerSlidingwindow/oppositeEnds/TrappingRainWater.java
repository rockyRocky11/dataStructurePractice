package com.data.structures.practice.TwoPointerSlidingwindow.oppositeEnds;

import java.util.ArrayDeque;
public class TrappingRainWater {
    public static void main(String[] args) {
        SolutionStack stack = new SolutionStack();
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(stack.trap(height));
    }

}
class SolutionStack {
    public int trap(int[] height) {
        int n = height.length;
        int waterTrapped =0;
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && height[i]>height[stack.peek()]){
                int top = stack.pop();
                if(stack.isEmpty())break;
                int width = i-stack.peek()-1;
                int currHeight = Math.min(height[i], height[stack.peek()]) - height[top];
                waterTrapped+=currHeight*width;
            }
            stack.push(i);
        }
        return waterTrapped;
    }
}

class SolutionTwoPointer {
    public int trap(int[] height) {
        int n = height.length;
        int l = 0;
        int r = n - 1;
        int lMax = 0;
        int rMax = 0;
        int waterTrapped = 0;
        while (l < r) {
            if (height[l] < height[r]) {
                if (height[l] > lMax) {
                    lMax = height[l];
                } else {
                    waterTrapped += lMax - height[l];
                }
                l++;
            } else {
                if (height[r] > rMax) {

                    rMax = height[r];
                } else {
                    waterTrapped += rMax - height[r];
                }
                r--;
            }
        }
        return waterTrapped;
    }
}

