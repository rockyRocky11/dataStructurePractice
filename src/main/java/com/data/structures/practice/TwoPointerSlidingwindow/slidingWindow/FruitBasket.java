package com.data.structures.practice.TwoPointerSlidingwindow.slidingWindow;

import java.util.HashMap;
import java.util.Map;

public class FruitBasket {
}

class SolutionFruitBasket {

    //Complexity: O(n) time; O(1) extra space (only ever 2 keys).
    public int totalFruit(int[] fruits) {
        int best = 0;
        int left = 0;
        int right = 0;
        Map<Integer, Integer> freq = new HashMap<>();
        int n = fruits.length;
        while (right < n) {
            freq.merge(fruits[right], 1, Integer::sum);

            while(freq.size()>2){
                int temp = fruits[left];
                freq.merge(temp, -1, Integer::sum);
                // System.out.println(freq);
                if(freq.get(temp)<=0){
                    freq.remove(temp);
                }
                left++;
            }
            // System.out.println("left "+left+" right"+right);
            best = Math.max(right+1-left, best);
            right++;
        }
        return best;
    }
}