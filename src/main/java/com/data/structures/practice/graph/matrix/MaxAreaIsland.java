package com.data.structures.practice.graph.matrix;

public class MaxAreaIsland {
}

class SolutionMaxAreaIsland {

    final static int[][] dirs = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    public int maxAreaOfIsland(int[][] grid) {

        int area = 0;
        int m = grid.length;
        int n = grid[0].length;

        if (m == 0 || n == 0)
            return area;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    area = Math.max(area, dfs(i, j, grid));
                }
            }
        }
        return area;
    }

    public int dfs(int i, int j, int[][] grid) {
        int area = 1;
        grid[i][j] = 0;
        for (int[] dir : dirs) {
            int x = dir[0] + i;
            int y = dir[1] + j;
            if (x >= 0 && y >= 0 && x < grid.length && y < grid[0].length && grid[x][y] == 1) {
                area += dfs(x, y, grid);
            }
        }
        return area;
    }
}