package com.data.structures.practice.TwoPointerSlidingwindow.fastSlow;

import com.data.structures.practice.linkedList.fundamentals.singly.ListNode;

public class RemoveNthNode {
}

class SolutionRemoveNthNode {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        ListNode fast = dummy;
        ListNode slow = dummy;

        // move fast n+1 steps ahead so slow stops right before target
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }

        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;   // delete target node
        return dummy.next;            // return new head
    }
}
