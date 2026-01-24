package com.data.structures.practice.graph.matrix;

import java.util.ArrayDeque;

public class WallsGraph {
}
class SolutionWallsGraph{

    private static final int INF = 2147483647; // per problem

    public void wallsAndGates(int[][] rooms) {
        if (rooms == null || rooms.length == 0 || rooms[0].length == 0)
            return;
        int[][] dirs = new int[][] { { 0, -1 }, { 0, 1 }, { 1, 0 }, { -1, 0 } };
        ArrayDeque<int[]> q = new ArrayDeque<>();
        int m = rooms.length;
        int n = rooms[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (rooms[i][j] == 0)
                    q.offer(new int[] { i, j });
            }
        }

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int i = curr[0];
            int j = curr[1];
            for (int[] dir : dirs) {
                int x = i + dir[0];
                int y = j + dir[1];
                if (x >= 0 && x < m && y >= 0 && y < n && rooms[x][y] != -1 && rooms[x][y] == INF) {
                    rooms[x][y] = rooms[i][j] + 1;
                    q.offer(new int[] { x, y });
                }
            }
        }

    }
}