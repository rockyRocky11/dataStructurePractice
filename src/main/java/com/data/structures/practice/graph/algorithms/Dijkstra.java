package com.data.structures.practice.graph.algorithms;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra {
    int[] dijkstra(int n, List<List<int[]>> graph, int src) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<int[]> pq =
                new PriorityQueue<>((a, b) -> a[0] - b[0]); // [dist, node]

        pq.offer(new int[]{0, src});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int d = cur[0], node = cur[1];

            //Java PQ does not support decrease-key efficiently.
            //So we have to remove old entries of node with old values
            if (d > dist[node]) continue; // stale entry, skip

            for (int[] nei : graph.get(node)) {
                int next = nei[0];
                int w = nei[1];

                if (dist[node] + w < dist[next]) {
                    dist[next] = dist[node] + w;
                    pq.offer(new int[]{dist[next], next});
                }
            }
        }
        return dist;
    }

}
