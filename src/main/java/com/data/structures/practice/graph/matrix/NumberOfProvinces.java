package com.data.structures.practice.graph.matrix;

import java.util.ArrayList;
import java.util.List;

public class NumberOfProvinces {


    /*⏱️ Complexity
    Time: O(n^2) because adjacency matrix has n^2 entries.

            Space: O(n) for visited + recursion stack.*/
    public int findCircleNum(int[][] isConnected) {
        int ans = 0;
        int[] v = new int[isConnected.length];
        for (int i = 0; i < isConnected.length; i++) {
            if (v[i] == 0) {
                dfs(isConnected, i, v);
                ans++;
            }

        }
        return ans;
    }

    public void dfs(int[][] isConnected, int src, int[] v) {
        if (v[src] == 1)
            return;
        v[src] = 1;
        for (int i = 0; i < isConnected[0].length; i++) {
            if (isConnected[src][i] == 1) {
                dfs(isConnected, i, v);
            }
        }

    }
}

class SolutionBest {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int provinces = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, isConnected, visited);
                provinces++;
            }
        }
        return provinces;
    }

    private void dfs(int i, int[][] isConnected, boolean[] visited) {
        visited[i] = true;
        for (int j = 0; j < isConnected.length; j++) {
            if (isConnected[i][j] == 1 && !visited[j]) {
                dfs(j, isConnected, visited);
            }
        }
    }
}


class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;

        // Build adjacency list
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (isConnected[i][j] == 1 && i != j) {
                    graph.get(i).add(j);
                }
            }
        }

        boolean[] visited = new boolean[n];
        int provinces = 0;

        // Count connected components
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, graph, visited);
                provinces++;
            }
        }

        return provinces;
    }

    private void dfs(int node, List<List<Integer>> graph, boolean[] visited) {
        visited[node] = true;
        for (int nei : graph.get(node)) {
            if (!visited[nei]) {
                dfs(nei, graph, visited);
            }
        }
    }
}

