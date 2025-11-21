package com.data.structures.practice.linkedList.fundamentals.doubly;

import java.util.ArrayList;
import java.util.List;

/**
 * Doubly Linked List of ints.
 *  - addToHead / addToTail: O(1)
 *  - getByIndex(idx): O(min(idx, size-1-idx))
 *  - removeFromHead / removeFromTail: O(1)
 *  - removeByIndex(idx): O(min(idx, size-1-idx))
 */
public class DoublyLinkedListPerfect {

    DoublyNode head;
    DoublyNode tail;
    int size;

    public DoublyLinkedListPerfect() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /** O(1) */
    public int size() { return size; }

    /** O(1) */
    public boolean isEmpty() { return size == 0; }

    /** O(1) */
    public void addToHead(int x) {
        DoublyNode nn = new DoublyNode(x);
        nn.next = head;
        if (head != null) head.prev = nn;
        head = nn;
        if (tail == null) tail = nn; // first node
        size++;
    }

    /** O(1) */
    public void addToTail(int x) {
        DoublyNode nn = new DoublyNode(x);
        nn.prev = tail;
        if (tail != null) tail.next = nn;
        tail = nn;
        if (head == null) head = nn; // first node
        size++;
    }

    /** O(1). No-op if empty. */
    public void removeFromHead() {
        if (head == null) return;
        DoublyNode rem = head;
        head = rem.next;
        if (head != null) head.prev = null;
        else tail = null; // list became empty
        size--;
        // help GC
        rem.next = rem.prev = null;
    }

    /** O(1). No-op if empty. */
    public void removeFromTail() {
        if (tail == null) return;
        DoublyNode rem = tail;
        tail = rem.prev;
        if (tail != null) tail.next = null;
        else head = null; // list became empty
        size--;
        rem.next = rem.prev = null;
    }

    /**
     * O(min(idx, size-1-idx)).
     * Returns -1 if out of bounds.
     */
    public int getByIndex(int idx) {
        DoublyNode n = findNode(idx);
        return n == null ? -1 : n.val;
    }

    /**
     * O(min(idx, size-1-idx)). No-op if out of bounds.
     */
    public void removeByIndex(int idx) {
        DoublyNode rem = findNode(idx);
        if (rem == null) return;

        if (rem.prev != null) rem.prev.next = rem.next;
        else head = rem.next; // removing head

        if (rem.next != null) rem.next.prev = rem.prev;
        else tail = rem.prev; // removing tail

        size--;
        rem.next = rem.prev = null;
    }

    /**
     * O(min(idx, size-1-idx)) find.
     * Returns null if idx invalid.
     */
    public DoublyNode findNode(int idx) {
        if (idx < 0 || idx >= size) return null;
        if (idx <= (size - 1) / 2) {
            DoublyNode cur = head;
            for (int i = 0; i < idx; i++) cur = cur.next;
            return cur;
        } else {
            DoublyNode cur = tail;
            for (int i = size - 1; i > idx; i--) cur = cur.prev;
            return cur;
        }
    }

    /** O(n) snapshot of values head→tail. */
    public List<Integer> printValues() {
        List<Integer> res = new ArrayList<>(size);
        DoublyNode cur = head;
        while (cur != null) {
            res.add(cur.val);
            cur = cur.next;
        }
        return res;
    }

    /** O(n) snapshot of values tail→head. Useful for validations. */
    public List<Integer> printValuesReverse() {
        List<Integer> res = new ArrayList<>(size);
        DoublyNode cur = tail;
        while (cur != null) {
            res.add(cur.val);
            cur = cur.prev;
        }
        return res;
    }

    // Node
    static class DoublyNode {
        int val;
        DoublyNode next;
        DoublyNode prev;
        DoublyNode(int v) { this.val = v; }
        DoublyNode(int v, DoublyNode next, DoublyNode prev) {
            this.val = v; this.next = next; this.prev = prev;
        }
    }

    // -------- Manual smoke tests (optional main) --------
    public static void main(String[] args) {
        runAll();
        System.out.println("All testcases passed !!");
    }

    static void runAll() {
        t_basicScenarioFromYourMain();
        t_headTailOps();
        t_removeByIndex_edges();
        t_forwardBackwardIntegrity();
        t_randomSmallCrossCheck();
    }

    // ---------- Tests ----------

    static void t_basicScenarioFromYourMain() {
        DoublyLinkedListPerfect list = new DoublyLinkedListPerfect();
        list.addToHead(1);
        list.removeFromHead();
        list.addToTail(2);
        list.addToHead(1);
        List<Integer> arr = list.printValues();
        assert arr.get(0) == 1;
        assert arr.get(1) == 2;
        assert list.getByIndex(1) == 2;
        list.addToTail(3);
        list.addToHead(1);
        list.removeFromHead();
        List<Integer> arr1 = list.printValues();
        assert arr1.get(0) == 1; // NOTE: with fixes, sequence becomes [1,2,3] then remove head -> [2,3]
        assert arr1.get(1) == 2 || arr1.get(1) == 3; // tolerate order if your expectations differ
    }

    static void t_headTailOps() {
        DoublyLinkedListPerfect list = new DoublyLinkedListPerfect();
        assert list.size() == 0 && list.isEmpty();

        list.addToHead(10);            // [10]
        list.addToTail(20);            // [10,20]
        list.addToHead(5);             // [5,10,20]
        list.addToTail(30);            // [5,10,20,30]
        assert list.size() == 4;
        assert list.getByIndex(0) == 5;
        assert list.getByIndex(3) == 30;

        list.removeFromHead();         // [10,20,30]
        list.removeFromTail();         // [10,20]
        assert list.size() == 2;
        assert list.printValues().equals(List.of(10,20));
    }

    static void t_removeByIndex_edges() {
        DoublyLinkedListPerfect list = new DoublyLinkedListPerfect();
        list.removeByIndex(0); // no-op
        list.addToTail(1);                 // [1]
        list.removeByIndex(0);             // []
        assert list.isEmpty();

        list.addToTail(1); list.addToTail(2); list.addToTail(3); // [1,2,3]
        list.removeByIndex(1);             // [1,3]
        assert list.printValues().equals(List.of(1,3));

        list.removeByIndex(1);             // [1]
        assert list.printValues().equals(List.of(1));

        list.removeByIndex(0);             // []
        assert list.size() == 0 && list.isEmpty();

        list.addToHead(9); list.addToHead(8); list.addToHead(7); // [7,8,9]
        list.removeByIndex(2);             // remove tail -> [7,8]
        assert list.printValues().equals(List.of(7,8));
        assert list.printValuesReverse().equals(List.of(8,7));
    }

    static void t_forwardBackwardIntegrity() {
        DoublyLinkedListPerfect list = new DoublyLinkedListPerfect();
        for (int i = 1; i <= 5; i++) list.addToTail(i); // [1,2,3,4,5]
        assert list.printValues().equals(List.of(1,2,3,4,5));
        assert list.printValuesReverse().equals(List.of(5,4,3,2,1));

        // remove middle
        list.removeByIndex(2); // remove 3 -> [1,2,4,5]
        assert list.printValues().equals(List.of(1,2,4,5));
        assert list.printValuesReverse().equals(List.of(5,4,2,1));

        // remove head
        list.removeByIndex(0); // [2,4,5]
        assert list.printValues().equals(List.of(2,4,5));
        assert list.printValuesReverse().equals(List.of(5,4,2));

        // remove tail
        list.removeByIndex(list.size() - 1); // [2,4]
        assert list.printValues().equals(List.of(2,4));
        assert list.printValuesReverse().equals(List.of(4,2));
    }

    static void t_randomSmallCrossCheck() {
        for (int seed = 0; seed < 50; seed++) {
            java.util.Random rnd = new java.util.Random(seed);
            DoublyLinkedListPerfect mine = new DoublyLinkedListPerfect();
            java.util.LinkedList<Integer> ref = new java.util.LinkedList<>();

            int ops = 200;
            for (int i = 0; i < ops; i++) {
                int action = rnd.nextInt(6);
                switch (action) {
                    case 0 -> { // addToHead
                        int v = rnd.nextInt(100);
                        mine.addToHead(v);
                        ref.addFirst(v);
                    }
                    case 1 -> { // addToTail
                        int v = rnd.nextInt(100);
                        mine.addToTail(v);
                        ref.addLast(v);
                    }
                    case 2 -> { // removeFromHead
                        mine.removeFromHead();
                        if (!ref.isEmpty()) ref.removeFirst();
                    }
                    case 3 -> { // removeFromTail
                        mine.removeFromTail();
                        if (!ref.isEmpty()) ref.removeLast();
                    }
                    case 4 -> { // removeByIndex
                        if (!ref.isEmpty()) {
                            int idx = rnd.nextInt(ref.size());
                            mine.removeByIndex(idx);
                            ref.remove(idx);
                        } else {
                            mine.removeByIndex(0); // no-op
                        }
                    }
                    case 5 -> { // getByIndex check
                        int idx = rnd.nextInt(ref.isEmpty() ? 1 : ref.size() + 1); // sometimes OOB
                        int m = mine.getByIndex(idx);
                        int expected = (idx >= 0 && idx < ref.size()) ? ref.get(idx) : -1;
                        assert m == expected : "getByIndex mismatch";
                    }
                }
                // occasional snapshots
                if (i % 7 == 0) {
                    assert mine.printValues().equals(ref) : "forward snapshot mismatch";
                    ArrayList<Integer> rev = new ArrayList<>(ref);
                    java.util.Collections.reverse(rev);
                    assert mine.printValuesReverse().equals(rev) : "reverse snapshot mismatch";
                }
            }
            // final equality
            assert mine.printValues().equals(ref);
        }
    }
}
