package com.data.structures.practice.graph.matrix;

import java.util.ArrayDeque;
import java.util.Queue;

public class MatrixZerosOnes {
}

class SolutionMatrixZerosOnes {
    public int[][] updateMatrix(int[][] mat) {
        if (mat == null)
            return mat;
        int m = mat.length;
        int n = mat[0].length;
        if (m == 0 && n == 0)
            return mat;

        //find zero
        Queue<int[]> q = new ArrayDeque<>();

        for (int k = 0; k < m; k++) {
            for (int l = 0; l < n; l++) {
                if (mat[k][l] == 0) {
                    q.offer(new int[]{k, l});
                } else {
                    mat[k][l] = -1;
                }
            }
        }

        int[][] dirs = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            for (int[] dir : dirs) {
                int x = curr[0] + dir[0];
                int y = curr[1] + dir[1];
                if (isValid(x, y, mat)) {
                    q.offer(new int[]{x, y});
                    mat[x][y] = mat[curr[0]][curr[1]] + 1;
                }
            }
        }
        return mat;
    }

    public boolean isValid(int i, int j, int[][] mat) {
        return i >= 0 && j >= 0 && i < mat.length && j < mat[0].length && mat[i][j] == -1;
    }
}