package com.data.structures.practice.graph.adjacentList;

import java.util.*;

public class MyAlienLanguage {
}


class SolutionAlienOrder {
    public String alienOrder(String[] words) {
        int n = words.length;

        Map<Character, Set<Character>> graph = new HashMap<>();
        for (String s : words) {
            for (char c : s.toCharArray()) {
                if (!graph.containsKey(c))
                    graph.put(c, new HashSet<>());
            }
        }
        for (int i = 1; i < n; i++) {
            String w1 = words[i - 1];
            String w2 = words[i];
            int j = 0;
            while (j < w1.length() && j < w2.length() && w1.charAt(j) == w2.charAt(j)) {
                j++;
            }
            if (j >= w1.length() || j >= w2.length()) {
                if (w2.length() < w1.length()) {
                    return "";
                }
                continue;
            }
            //System.out.println(w1.charAt(j) + " " + w2.charAt(j));

            Set<Character> set = graph.get(w1.charAt(j));
            set.add(w2.charAt(j));
            graph.put(w1.charAt(j), set);
        }
        //System.out.println(graph);

        int len = graph.size();

        int[] in = new int[26];
        for (int j = 0; j < 26; j++) {
            for (char c : graph.getOrDefault((char) ('a' + j), new HashSet<>())) {
                in[c - 'a']++;
            }
        }
        Queue<Character> q = new ArrayDeque<>();
        for (int j = 0; j < 26; j++) {
            if (in[j] == 0 && graph.containsKey((char) ('a' + j)))
                q.offer((char) ('a' + j));
        }

        StringBuilder sb = new StringBuilder();
        //System.out.println(q);
        //System.out.println(Arrays.toString(in));
        while (!q.isEmpty()) {
            char node = q.poll();
            sb.append(node);
            for (char c : graph.get(node)) {
                if (--in[c - 'a'] == 0)
                    q.offer(c);
            }
        }

        return sb.length() == len ? sb.toString() : "";
    }
}