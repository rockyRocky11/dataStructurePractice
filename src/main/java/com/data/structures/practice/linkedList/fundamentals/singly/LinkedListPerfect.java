package com.data.structures.practice.linkedList.fundamentals.singly;



import java.util.ArrayList;
import java.util.NoSuchElementException;

/**
 * Singly Linked List (int values)
 * Operations (n = size):
 *  - get(index): O(n)
 *  - insertHead(val): O(1)
 *  - insertTail(val): O(1)
 *  - remove(index): O(n) (O(1) for head)
 */
public class LinkedListPerfect {

    private Node head;
    private Node tail;
    private int size;

    public LinkedListPerfect() {
        head = null;
        tail = null;
        size = 0;
    }

    /** Number of elements. O(1). */
    public int size() {
        return size;
    }

    /** True if list has no elements. O(1). */
    public boolean isEmpty() {
        return size == 0;
    }

    /** Returns value at index or -1 if out of bounds. O(n). */
    public int get(int index) {
        if (index < 0 || index >= size) return -1;
        return nodeAt(index).val;
    }

    /** Inserts at head. O(1). */
    public void insertHead(int val) {
        Node newHead = new Node(val, head);
        head = newHead;
        if (tail == null) {
            tail = newHead;
        }
        size++;
    }

    /** Inserts at tail. O(1). */
    public void insertTail(int val) {
        Node newNode = new Node(val, null);
        if (tail == null) {
            // empty list
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    /**
     * Removes node at index.
     * Returns true if a node was removed, false if index invalid. O(n).
     */
    public boolean remove(int index) {
        if (index < 0 || index >= size) return false;

        if (index == 0) {
            // remove head
            head = head.next;
            if (head == null) {
                // list became empty
                tail = null;
            }
            size--;
            return true;
        }

        // find previous node
        Node prev = nodeAt(index - 1);
        Node toRemove = prev.next; // not null because index < size
        prev.next = toRemove.next;

        if (toRemove == tail) {
            // removed last element
            tail = prev;
        }

        size--;
        return true;
    }

    /** Returns all values from head to tail. O(n). */
    public ArrayList<Integer> getValues() {
        ArrayList<Integer> res = new ArrayList<>(size);
        Node cur = head;
        while (cur != null) {
            res.add(cur.val);
            cur = cur.next;
        }
        return res;
    }

    // ====== Helpers ======

    /** Returns node at index (0 <= index < size). O(n). */
    Node nodeAt(int index) {
        if (index < 0 || index >= size) throw new NoSuchElementException("index out of bounds");
        Node cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        return cur;
    }

    // ====== Node ======
    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
        Node(int val, Node next) { this.val = val; this.next = next; }
    }
}

