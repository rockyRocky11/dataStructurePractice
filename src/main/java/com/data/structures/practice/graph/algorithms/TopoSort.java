package com.data.structures.practice.graph.algorithms;

import java.util.*;


public class TopoSort {

    public int[] topoSortKhan(int n, List<List<Integer>> graph) {
        Map<Character, Set<Character>> s = new HashMap<>();
        for (char c : s.get('s')) {

        }
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) {
            for (int nei : graph.get(i)) {
                indegree[nei]++;
            }
        }

        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) q.offer(i);
        }

        int[] order = new int[n];
        int idx = 0;

        while (!q.isEmpty()) {
            int node = q.poll();
            order[idx++] = node;

            for (int nei : graph.get(node)) {
                if (--indegree[nei] == 0) q.offer(nei);
            }
        }

        return idx == n ? order : new int[0]; // empty means cycle
    }

    public List<Integer> topoSortDFS(int n, List<List<Integer>> graph) {
        int[] state = new int[n];
        List<Integer> res = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (state[i] == 0) {
                if (!dfs(i, graph, state, res))
                    return new ArrayList<>(); // cycle
            }
        }

        Collections.reverse(res);
        return res;
    }

    private boolean dfs(int node, List<List<Integer>> graph, int[] state, List<Integer> res) {
        state[node] = 1;

        for (int nei : graph.get(node)) {
            if (state[nei] == 1) return false;
            if (state[nei] == 0 && !dfs(nei, graph, state, res)) return false;
        }

        state[node] = 2;
        res.add(node);
        return true;
    }

    public int[] topoSort(int n, List<List<Integer>> graph) {
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) {
            for (int nei : graph.get(i)) {
                indegree[nei]++;
            }
        }

        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) q.offer(i);
        }

        int[] order = new int[n];
        int idx = 0;

        while (!q.isEmpty()) {
            int node = q.poll();
            order[idx++] = node;

            for (int nei : graph.get(node)) {
                if (--indegree[nei] == 0) q.offer(nei);
            }
        }

        return idx == n ? order : new int[0]; // empty means cycle
    }

}

