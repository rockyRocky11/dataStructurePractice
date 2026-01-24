package com.data.structures.practice.graph.edgeList;

import java.util.ArrayList;
import java.util.List;

public class SafeNode {
}

class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int v = graph.length;
        List<Integer> res = new ArrayList<>();
        int[] state = new int[v];
        for (int i = 0; i < v; i++) {
            if (dfs(i, graph, state, res)) {
                res.add(i);
            }
        }
        return res;
    }

    public boolean dfs(int src, int[][] graph, int[] state, List<Integer> res) {
        if (state[src] != 0)
            return state[src] == 2;
        state[src] = 1;
        for (int x : graph[src]) {
            if (!dfs(x, graph, state, res)) {
                return false;
            }
        }
        state[src] = 2;
        return true;
    }
}