package com.data.structures.practice.graph.matrix;

import java.util.Arrays;
import java.util.PriorityQueue;

public class MinimumPathEffort {
}

class SolutionMinimumPathEffort {
    public static final int[][] dirs = new int[][]{{0, 1}, {1, 0}, {-1, 0}, {0, -1}};

    public int minimumEffortPath(int[][] heights) {

        int m = heights.length;
        int n = heights[0].length;
        int[][] dist = new int[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }
        dist[0][0] = 0;
        //min queue
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);//sorted based on efforts
        pq.offer(new int[]{0, 0, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            //stale
            if (curr[0] > dist[curr[1]][curr[2]])
                continue;

            if (curr[1] == m - 1 && curr[2] == n - 1) {
                return curr[0];
            }
            for (int[] dir : dirs) {
                int x = curr[1] + dir[0];
                int y = curr[2] + dir[1];
                if (x < 0 || x >= m || y < 0 || y >= n)
                    continue;
                int diff = Math.abs(heights[curr[1]][curr[2]] - heights[x][y]);
                int newEffort = Math.max(curr[0], diff);
                if (newEffort < dist[x][y]) {
                    dist[x][y] = newEffort;
                    pq.offer(new int[]{dist[x][y], x, y});
                }
            }
        }

        return dist[m - 1][n - 1];
    }
}