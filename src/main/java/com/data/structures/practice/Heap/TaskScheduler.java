package com.data.structures.practice.Heap;

import java.util.*;
public class TaskScheduler {
}
class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for (int c : tasks) {
            freq[c - 'A']++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i : freq) {
            if(i>0) pq.offer(i);
        }

        Queue<int[]> dq = new ArrayDeque<>();
        int time = 0;
        while (!pq.isEmpty() || !dq.isEmpty()) {
            time++;
            if (!dq.isEmpty() && dq.peek()[1] == time) {
                pq.offer(dq.poll()[0]);
            }
            if (!pq.isEmpty()) {
                int i = pq.poll()-1;
                if (i > 0) {
                    dq.offer(new int[] { i , time + n + 1 });
                }
            }
        }
        return time;
    }
}