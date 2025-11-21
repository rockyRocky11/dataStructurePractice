package com.data.structures.practice.linkedList.fundamentals.lru;

import java.util.*;

public class LRUCachePerfect {

    private final Map<Integer, LRUNode> map = new HashMap<>();
    private final int cap;

    // Doubly linked list: most-recent at head, least-recent at tail
    private LRUNode head;
    private LRUNode tail;
    private int size;

    public LRUCachePerfect(int cap) {
        if (cap <= 0) throw new IllegalArgumentException("capacity must be > 0");
        this.cap = cap;
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /** Return value or -1 if not present; move to front if hit. O(1) */
    public int getByKey(int k) {
        LRUNode node = map.get(k);
        if (node == null) return -1;
        moveToFront(node);
        return node.v;
    }

    /** Insert or update; always move to front; evict LRU if needed. O(1) */
    public void put(int k, int v) {
        LRUNode node = map.get(k);
        if (node != null) {
            node.v = v;
            moveToFront(node);
            return;
        }
        // new node
        LRUNode nn = new LRUNode(k, v);
        addFirst(nn);
        map.put(k, nn);
        size++;
        if (size > cap) {
            // evict LRU at tail
            LRUNode evicted = removeLast();
            if (evicted != null) {
                map.remove(evicted.k);
                size--;
            }
        }
    }

    /** Returns values from MRU->LRU (head to tail). O(n) */
    public List<Integer> getAllValues() {
        List<Integer> out = new ArrayList<>(size);
        LRUNode cur = head;
        while (cur != null) {
            out.add(cur.v);
            cur = cur.next;
        }
        return out;
    }

    /** Returns keys from MRU->LRU, handy for verifying order. O(n) */
    public List<Integer> getAllKeys() {
        List<Integer> out = new ArrayList<>(size);
        LRUNode cur = head;
        while (cur != null) {
            out.add(cur.k);
            cur = cur.next;
        }
        return out;
    }

    // ===== Doubly linked list helpers =====

    private void addFirst(LRUNode node) {
        node.prev = null;
        node.next = head;
        if (head != null) head.prev = node;
        head = node;
        if (tail == null) tail = node; // first ever
    }

    private void removeNode(LRUNode node) {
        LRUNode p = node.prev;
        LRUNode n = node.next;
        if (p != null) p.next = n;
        else head = n; // removing head

        if (n != null) n.prev = p;
        else tail = p; // removing tail

        // help GC (and avoid accidental reuse bugs)
        node.prev = node.next = null;
    }

    private void moveToFront(LRUNode node) {
        if (node == head) return;
        removeNode(node);
        addFirst(node);
    }

    /** Remove and return tail node (LRU); null if empty. O(1) */
    private LRUNode removeLast() {
        if (tail == null) return null;
        LRUNode rem = tail;
        removeNode(rem);
        return rem;
    }

    // ===== Node =====
    static class LRUNode {
        int k, v;
        LRUNode next, prev;
        LRUNode(int k, int v) { this.k = k; this.v = v; }
    }

    // ===== Manual tests =====
    public static void main(String[] args) {
        runAll();
        System.out.println("All LRU testcases passed ✔");
    }

    private static void runAll() {
        t_basic_put_get_order();
        t_update_existing_moves_front();
        t_capacity_eviction();
        t_get_moves_to_front();
        t_capacity_one();
        t_mixed_sequence();
        t_crosscheck_linkedhashmap();
        t_many_overwrites_no_growth();
        t_reinsert_after_eviction();
    }

    // tiny assert helpers
    private static void check(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }
    private static void eq(Object a, Object b, String msg) {
        if (!Objects.equals(a, b)) {
            throw new AssertionError(msg + " expected=" + a + " actual=" + b);
        }
    }

    // ---------- Tests ----------

    private static void t_basic_put_get_order() {
        LRUCachePerfect c = new LRUCachePerfect(3);
        c.put(1, 1); c.put(2, 2); c.put(3, 3); // MRU->LRU: [3,2,1]
        eq(List.of(3,2,1), c.getAllValues(), "order after 3 puts");
        check(c.getByKey(2) == 2, "get(2)");
        // now 2 becomes MRU: [2,3,1]
        eq(List.of(2,3,1), c.getAllValues(), "order after get(2)");
    }

    private static void t_update_existing_moves_front() {
        LRUCachePerfect c = new LRUCachePerfect(2);
        c.put(1, 1); c.put(2, 2);              // [2,1]
        c.put(1, 10);                          // update 1 -> [1,2]
        check(c.getByKey(1) == 10, "updated value");
        eq(List.of(10,2), c.getAllValues(), "values reflect update & MRU");
        eq(List.of(1,2), c.getAllKeys(), "keys reflect update & MRU");
    }

    private static void t_capacity_eviction() {
        LRUCachePerfect c = new LRUCachePerfect(2);
        c.put(1, 1); c.put(2, 2);              // [2,1]
        c.put(3, 3);                           // evict LRU=1 -> [3,2]
        check(c.getByKey(1) == -1, "1 evicted");
        check(c.getByKey(2) == 2, "2 present");
        check(c.getByKey(3) == 3, "3 present");
        eq(List.of(3,2), c.getAllKeys(), "keys after eviction");
    }

    private static void t_get_moves_to_front() {
        LRUCachePerfect c = new LRUCachePerfect(3);
        c.put(1, 1); c.put(2, 2); c.put(3, 3); // [3,2,1]
        check(c.getByKey(1) == 1, "get 1");
        // [1,3,2]
        eq(List.of(1,3,2), c.getAllKeys(), "after get(1)");
        check(c.getByKey(3) == 3, "get 3");
        // [3,1,2]
        eq(List.of(3,1,2), c.getAllKeys(), "after get(3)");
    }

    private static void t_capacity_one() {
        LRUCachePerfect c = new LRUCachePerfect(1);
        c.put(1, 1);            // [1]
        c.put(2, 2);            // evict 1 -> [2]
        check(c.getByKey(1) == -1, "1 evicted in cap=1");
        check(c.getByKey(2) == 2, "2 present");
        c.put(2, 20);           // update same key
        eq(List.of(20), c.getAllValues(), "update in cap=1");
    }

    private static void t_mixed_sequence() {
        LRUCachePerfect c = new LRUCachePerfect(3);
        c.put(1, 1); c.put(2, 2); c.put(3, 3);         // [3,2,1]
        c.getByKey(2);                                 // [2,3,1]
        c.put(4, 4);                                   // evict 1 -> [4,2,3]
        eq(List.of(4,2,3), c.getAllKeys(), "mixed seq keys");
        check(c.getByKey(1) == -1, "1 evicted");
        c.put(2, 200);                                 // update & move front -> [2,4,3]
        eq(List.of(2,4,3), c.getAllKeys(), "after update 2");
        eq(List.of(200,4,3), c.getAllValues(), "after update 2 values");
    }

    private static void t_crosscheck_linkedhashmap() {
        int cap = 3;
        LRUCachePerfect mine = new LRUCachePerfect(cap);

        // Reference LRU via LinkedHashMap in access-order mode
        LinkedHashMap<Integer,Integer> ref = new LinkedHashMap<>(16, 0.75f, true);

        // helper to apply eviction on ref
        Runnable evictRef = () -> {
            while (ref.size() > cap) {
                Integer eldest = ref.keySet().iterator().next();
                ref.remove(eldest);
            }
        };

        // sequence
        int[] ops = {1,2,3,2,4,3,5,2};
        for (int x : ops) {
            mine.put(x, x);
            ref.put(x, x);
            evictRef.run();
        }
        // compare keys MRU->LRU
        List<Integer> refOrder = new ArrayList<>(ref.keySet());
        Collections.reverse(refOrder); // LinkedHashMap iteration is LRU->MRU; flip it
        eq(refOrder, mine.getAllKeys(), "LinkedHashMap access-order cross-check");

        // compare random gets
        int[] gets = {2,5,3,2};
        for (int g : gets) {
            check(mine.getByKey(g) == ref.getOrDefault(g, -1), "get matches ref");
            if (ref.containsKey(g)) { ref.get(g); } // touch for access order
        }
        refOrder = new ArrayList<>(ref.keySet());
        Collections.reverse(refOrder);
        eq(refOrder, mine.getAllKeys(), "post-get order matches ref");
    }

    private static void t_many_overwrites_no_growth() {
        LRUCachePerfect c = new LRUCachePerfect(2);
        c.put(1, 1); c.put(1, 10); c.put(1, 100); // always same key
        eq(List.of(1), c.getAllKeys(), "single key only");
        eq(List.of(100), c.getAllValues(), "latest value");
        check(c.getByKey(1) == 100, "get latest");
    }

    private static void t_reinsert_after_eviction() {
        LRUCachePerfect c = new LRUCachePerfect(2);
        c.put(1, 1); c.put(2, 2); // [2,1]
        c.put(3, 3);              // evict 1 -> [3,2]
        check(c.getByKey(1) == -1, "1 evicted");
        c.put(1, 10);             // insert again -> [1,3] (evicts 2)
        eq(List.of(1,3), c.getAllKeys(), "1 reinserted, 2 evicted");
        check(c.getByKey(2) == -1, "2 evicted");
        check(c.getByKey(1) == 10, "1 present with new value");
    }
}
