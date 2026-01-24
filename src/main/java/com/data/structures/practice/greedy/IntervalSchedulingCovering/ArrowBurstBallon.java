package com.data.structures.practice.greedy.IntervalSchedulingCovering;
import java.util.*;

public class ArrowBurstBallon {
}

//Complexity: O(n log n) time (sort), O(1) extra space.

class SolutionArrowBurstBallon {
    public int findMinArrowShots(int[][] points) {
        if (points == null || points.length == 0) return 0;

        Arrays.sort(points, (a, b) -> {
            int cmp = Integer.compare(a[1], b[1]);   // sort by right end
            return (cmp != 0) ? cmp : Integer.compare(a[0], b[0]);
        });

        int arrows = 1;
        int exit = points[0][1];                     // place first arrow at first interval's end

        for (int i = 1; i < points.length; i++) {
            // If current start is beyond the last arrow's position, we need a new arrow
            if (points[i][0] > exit) {
                arrows++;
                exit = points[i][1];                 // place it at this interval's end
            }
            // else: it overlaps; existing arrow at 'exit' already bursts it
        }
        return arrows;
    }
}
