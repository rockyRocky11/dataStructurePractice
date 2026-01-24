package com.data.structures.practice.TwoPointerSlidingwindow.oppositeEnds;

public class ContainerWithMostWater {
    public static void main(String[] args) {

        int[] height = {1,8,6,2,5,4,8,3,7};
       // int[] height = {8,10,14,0,13,10,9,9,11,11};
        //int[] height = {1,2,3,1000,9};
        //int[] height = {1,2,4,3};
        //int[] height = {1,1};

        System.out.println(maxArea(height));

    }

   /* ⏱️ Time and Space Complexity:
    Time: O(n)

    Space: O(1)*/
    public static int maxArea(int[] height) {
            int l = 0, r = height.length - 1;
            int best = 0;

            while (l < r) {
                int left = height[l], right = height[r];
                int minH = left < right ? left : right;
                int width = r - l;
                best = Math.max(best, minH * width);

                // Move the side that limits the area,
                // and skip any heights that are ≤ current minH (dominated).
                if (left <= right) {
                    while (l < r && height[l] <= minH) l++;
                } else {
                    while (l < r && height[r] <= minH) r--;
                }
            }
            return best;
        }
}
