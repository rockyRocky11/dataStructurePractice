package com.data.structures.practice.linkedList.fundamentals.singly;


import java.util.*;
import java.util.function.Supplier;

public class LinkedListTestRunner {

    public static void main(String[] args) {
        int passed = 0, failed = 0;

        passed += run("empty_list_get_and_remove", LinkedListTestRunner::testEmptyListOps) ? 1 : 0;
        failed += (passed == 1 ? 0 : 1);

        passed += run("insert_head_tail_and_get", LinkedListTestRunner::testInsertHeadTailAndGet) ? 1 : 0;
        failed += (passed == 2 ? 0 : 1);

        passed += run("remove_head_middle_tail", LinkedListTestRunner::testRemoveHeadMiddleTail) ? 1 : 0;
        failed += (passed == 3 ? 0 : 1);

        passed += run("sequence_mixed_ops", LinkedListTestRunner::testSequenceMixedOps) ? 1 : 0;
        failed += (passed == 4 ? 0 : 1);

        passed += run("randomized_small_crosscheck", LinkedListTestRunner::testRandomizedCrossCheck) ? 1 : 0;
        failed += (passed == 5 ? 0 : 1);

        System.out.println("\n==== SUMMARY ====");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        if (failed == 0) System.out.println("All good ✔");
    }

    // --- tiny assertion helpers ---
    static void assertEquals(Object exp, Object act, String msg) {
        if (!Objects.equals(exp, act)) {
            throw new AssertionError(msg + " | expected=" + exp + " actual=" + act);
        }
    }
    static void assertTrue(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg + " | expected=true actual=false");
    }
    static void assertFalse(boolean cond, String msg) {
        if (cond) throw new AssertionError(msg + " | expected=false actual=true");
    }

    static boolean run(String name, Supplier<Void> test) {
        try {
            test.get();
            System.out.println("[PASS] " + name);
            return true;
        } catch (AssertionError ae) {
            System.out.println("[FAIL] " + name + " -> " + ae.getMessage());
            return false;
        } catch (Throwable t) {
            System.out.println("[FAIL] " + name + " -> " + t);
            return false;
        }
    }

    // ====== tests ======

    // empty list: get out-of-bounds, remove invalid
    static Void testEmptyListOps() {
        LinkedListPerfect list = new LinkedListPerfect();
        assertTrue(list.isEmpty(), "empty at start");
        assertEquals(0, list.size(), "size 0");

        assertEquals(-1, list.get(0), "get(0) should return -1 on empty");
        assertFalse(list.remove(0), "remove(0) should be false on empty");
        assertFalse(list.remove(-1), "remove(-1) false");
        return null;
    }

    static Void testInsertHeadTailAndGet() {
        LinkedListPerfect list = new LinkedListPerfect();

        list.insertHead(10);  // [10]
        list.insertTail(20);  // [10,20]
        list.insertHead(5);   // [5,10,20]
        list.insertTail(30);  // [5,10,20,30]

        assertEquals(4, list.size(), "size after inserts");
        assertEquals(5, list.get(0), "get(0)");
        assertEquals(10, list.get(1), "get(1)");
        assertEquals(20, list.get(2), "get(2)");
        assertEquals(30, list.get(3), "get(3)");

        // OOB gets
        assertEquals(-1, list.get(-1), "get(-1)");
        assertEquals(-1, list.get(4), "get(4) oob");

        // snapshot
        assertEquals(List.of(5,10,20,30), list.getValues(), "values snapshot");
        return null;
    }

    static Void testRemoveHeadMiddleTail() {
        LinkedListPerfect list = new LinkedListPerfect();
        list.insertTail(1);
        list.insertTail(2);
        list.insertTail(3);
        list.insertTail(4);   // [1,2,3,4]

        // remove head
        assertTrue(list.remove(0), "remove head");
        assertEquals(List.of(2,3,4), list.getValues(), "after head removal");

        // remove middle (index 1 -> value 3)
        assertTrue(list.remove(1), "remove middle");
        assertEquals(List.of(2,4), list.getValues(), "after middle removal");

        // remove tail (index 1 -> value 4)
        assertTrue(list.remove(1), "remove tail");
        assertEquals(List.of(2), list.getValues(), "after tail removal");

        // remove last remaining
        assertTrue(list.remove(0), "remove last");
        assertTrue(list.isEmpty(), "list empty");
        assertEquals(0, list.size(), "size 0");
        return null;
    }

    static Void testSequenceMixedOps() {
        LinkedListPerfect list = new LinkedListPerfect();

        list.insertHead(3);   // [3]
        list.insertHead(2);   // [2,3]
        list.insertTail(4);   // [2,3,4]
        list.insertHead(1);   // [1,2,3,4]
        list.insertTail(5);   // [1,2,3,4,5]
        assertEquals(List.of(1,2,3,4,5), list.getValues(), "built");

        // remove middle (value 3 at index 2)
        assertTrue(list.remove(2), "remove middle");
        assertEquals(List.of(1,2,4,5), list.getValues(), "after rm mid");

        // remove tail
        assertTrue(list.remove(list.size() - 1), "remove tail");
        assertEquals(List.of(1,2,4), list.getValues(), "after rm tail");

        // remove head
        assertTrue(list.remove(0), "remove head");
        assertEquals(List.of(2,4), list.getValues(), "after rm head");

        // more ops
        list.insertTail(6);   // [2,4,6]
        list.insertHead(0);   // [0,2,4,6]
        assertEquals(List.of(0,2,4,6), list.getValues(), "after more inserts");

        // invalid removes
        assertFalse(list.remove(-1), "remove(-1) false");
        assertFalse(list.remove(4), "remove(oob) false");
        return null;
    }

    // randomized small test: compare against java.util.LinkedListPerfect as oracle
    static Void testRandomizedCrossCheck() {
        for (int seed = 0; seed < 50; seed++) {
            Random rnd = new Random(seed);
            LinkedListPerfect my = new LinkedListPerfect();
            java.util.LinkedList<Integer> ref = new java.util.LinkedList<>();

            int ops = 200;
            for (int i = 0; i < ops; i++) {
                int action = rnd.nextInt(5);
                switch (action) {
                    case 0 -> { // insertHead
                        int v = rnd.nextInt(100);
                        my.insertHead(v);
                        ref.addFirst(v);
                    }
                    case 1 -> { // insertTail
                        int v = rnd.nextInt(100);
                        my.insertTail(v);
                        ref.addLast(v);
                    }
                    case 2 -> { // remove at random valid index (if any)
                        if (!ref.isEmpty()) {
                            int idx = rnd.nextInt(ref.size());
                            boolean ok = my.remove(idx);
                            int removed = ref.remove(idx).intValue();
                            // ok must be true; and sizes equal
                            assertTrue(ok, "remove should succeed");
                            assertEquals(ref.size(), my.size(), "size after remove");
                        } else {
                            assertFalse(my.remove(0), "remove on empty should be false");
                        }
                    }
                    case 3 -> { // get at random index; compare value (-1 if OOB)
                        int idx = rnd.nextInt( ref.isEmpty() ? 1 : (ref.size()+1) ); // allow OOB
                        int gv = my.get(idx);
                        int expected = (idx >= 0 && idx < ref.size()) ? ref.get(idx) : -1;
                        assertEquals(expected, gv, "get vs ref at idx=" + idx);
                    }
                    case 4 -> { // snapshot compare
                        List<Integer> snap = my.getValues();
                        assertEquals(ref, snap, "snapshot equals");
                    }
                }
            }
            // final snapshot
            assertEquals(ref, my.getValues(), "final snapshot equals seed=" + seed);
        }
        return null;
    }
}

