package com.data.structures.practice.graph.algorithms;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class ZeroOneBFS {
}

class SolutionZeroOneBFS {
    public int[] zeroOneBFS(int n, List<int[]>[] graph, int src) {

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        Deque<Integer> dq = new ArrayDeque<>();
        dq.offer(src);

        while (!dq.isEmpty()) {
            int node = dq.pollFirst();

            for (int[] nei : graph[node]) {
                int next = nei[0];
                int weight = nei[1];

                if (dist[node] + weight < dist[next]) {
                    dist[next] = dist[node] + weight;

                    if (weight == 0)
                        dq.offerFirst(next);
                    else
                        dq.offerLast(next);
                }
            }
        }
        return dist;
    }
}
