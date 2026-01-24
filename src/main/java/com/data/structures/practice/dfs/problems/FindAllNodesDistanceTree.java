package com.data.structures.practice.dfs.problems;

import java.util.*;

public class FindAllNodesDistanceTree {
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int x) {
        val = x;
    }
}

class SolutionFindAllNodesDistanceTree {

    private List<Integer> ans = new ArrayList<>();
    private TreeNode target;
    private int K;

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        this.target = target;
        this.K = k;
        dfsFromRoot(root);
        return ans;
    }

    // Returns distance from `node` to `target` if target is in this subtree; else -1
    private int dfsFromRoot(TreeNode node) {
        if (node == null) return -1;

        if (node == target) {
            collectDown(node, K); // all nodes K below target
            return 0;             // distance to target is 0
        }

        int left = dfsFromRoot(node.left);
        if (left != -1) { // target is in left subtree at distance `left`
            if (left + 1 == K) {
                ans.add(node.val); // current node is exactly K from target
            } else {
                // need nodes on the "other side" (right subtree)
                collectDown(node.right, K - left - 2);
            }
            return left + 1;
        }

        int right = dfsFromRoot(node.right);
        if (right != -1) { // target is in right subtree at distance `right`
            if (right + 1 == K) {
                ans.add(node.val);
            } else {
                collectDown(node.left, K - right - 2);
            }
            return right + 1;
        }

        return -1; // target not in this subtree
    }

    // Collect nodes exactly `dist` edges below `node`
    private void collectDown(TreeNode node, int dist) {
        if (node == null || dist < 0) return;
        if (dist == 0) {
            ans.add(node.val);
            return;
        }
        collectDown(node.left, dist - 1);
        collectDown(node.right, dist - 1);
    }
}
