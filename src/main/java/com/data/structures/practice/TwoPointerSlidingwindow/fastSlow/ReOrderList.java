package com.data.structures.practice.TwoPointerSlidingwindow.fastSlow;


import com.data.structures.practice.linkedList.fundamentals.singly.ListNode;

public class ReOrderList {
}

class SolutionBetterWay {
    public void reorderList(ListNode head) {

        ListNode slow = head, fast = head;
        // 1) Find middle (slow ends at end of first half)
        while (fast != null && fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        // 2) Reverse second half, detach first half
        ListNode second = reverse(slow.next);
        slow.next = null;

        // 3) Merge: alternate nodes from first and reversed second
        ListNode front = head;
        while (second != null) {
            ListNode n1 = front.next;
            ListNode n2 = second.next;

            front.next = second;
            second.next = n1;

            front = n1;
            second = n2;
        }
        // tail naturally terminates; no need to set head or null anything else
    }

    public ListNode reverse(ListNode head) {

        ListNode reverse = null, curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            ListNode temp = curr;
            temp.next = reverse;
            reverse = temp;
            curr = next;
        }
        return reverse;
    }
}
class SolutionUsingCopying {
    public void reorderList(ListNode head) {

        ListNode reverse = null;
        ListNode curr = head;
        int total = 0;
        while (curr != null) {
            ListNode temp = new ListNode(curr.val);
            curr = curr.next;
            temp.next = reverse;
            reverse = temp;
            total++;
        }

        int idx = 0;
        ListNode dummy = new ListNode(-1), temp = dummy;
        curr = head;
        while (idx < total / 2) {
            temp.next = curr;
            ListNode next = curr.next;
            temp = temp.next;

            //append reverse node
            temp.next = reverse;
            temp = temp.next;

            //Move forward
            reverse = reverse.next;
            curr = next;
            idx++;
        }

        if (total % 2 != 0) {
            temp.next = reverse;//you can use either reverse or curr here
            temp = temp.next;
        }

        //disconnect here
        temp.next = null;
        head = dummy.next;
    }
}

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
