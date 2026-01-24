package com.data.structures.practice.graph.adjacentList;

import java.util.*;

public class SortAndGroup {
}

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int m1 = m;
        Map<Integer, Integer> gn = new HashMap<>();
        //Set Group Name to Items
        for (int i = 0; i < group.length; i++) {
            if (group[i] == -1) {
                gn.put(i, m1++);
            } else {
                gn.put(i, group[i]);
            }
        }
        //System.out.println(gn);

        //Building Two graphs
        Map<Integer, Set<Integer>> ig = new HashMap<>();
        Map<Integer, Set<Integer>> gg = new HashMap<>();

        for (int i = 0; i < m1; i++) {
            gg.put(i, new HashSet());
        }
        for (int i = 0; i < n; i++) {
            ig.put(i, new HashSet());
        }
        int[] in = new int[n];
        int[] ing = new int[m1];
        for (int i = 0; i < n; i++) {
            int gi = gn.get(i);
            for (int pre : beforeItems.get(i)) {
                int gp = gn.get(pre);
                if (ig.get(pre).add(i)) {
                    in[i]++;
                }

                if (gi != gp) {
                    if (gg.get(gp).add(gi)) {
                        ing[gi]++;

                    }
                }
            }
        }

        //System.out.println(ig);
        // System.out.println(gg);
        // System.out.println("in " + Arrays.toString(in));
        // System.out.println("ing " + Arrays.toString(ing));


        //Topo order for group and item
        int[] oi = buildTopo(ig, in, n);
        if (oi.length != n)
            return new int[0];
        int[] oig = buildTopo(gg, ing, m1);
        if (oig.length != m1)
            return new int[0];

        //Building final result with topo groups and items
        Map<Integer, List<Integer>> grouped = new HashMap<>();
        for (int i = 0; i < m1; i++) {
            grouped.putIfAbsent(i, new ArrayList());
        }

        for (int i = 0; i < n; i++) {
            grouped.get(gn.get(oi[i])).add(oi[i]);
        }

        List<Integer> res = new ArrayList<>();
        for (int g : oig) {
            res.addAll(grouped.getOrDefault(g, new ArrayList()));
        }
        return res.stream().mapToInt(x -> x).toArray();
    }

    public int[] buildTopo(Map<Integer, Set<Integer>> graph, int[] inDegree, int len) {
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < len; i++) {
            if (inDegree[i] == 0)
                q.offer(i);
        }
        int[] topoOrder = new int[len];
        int idx = 0;
        while (!q.isEmpty()) {
            int node = q.poll();
            topoOrder[idx++] = node;
            for (int nei : graph.getOrDefault(node, new HashSet<>())) {
                if (--inDegree[nei] == 0)
                    q.offer(nei);
            }
        }
        return idx == len ? topoOrder : new int[0];
    }
}