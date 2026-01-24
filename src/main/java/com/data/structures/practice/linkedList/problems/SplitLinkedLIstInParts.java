package com.data.structures.practice.linkedList.problems;

public class SplitLinkedLIstInParts {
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
class SolutionSplitLinkedLIstInParts {
    public ListNode[] splitListToParts(ListNode head, int k) {
        int total = 0;
        ListNode curr = head;
        while (curr != null) {
            curr = curr.next;
            total++;
        }

        ListNode[] res = new ListNode[k];
        curr = head;
        int idx = 0;
        //If total of node is less than or equal to k then each index in list can hold only 1 node or null
        if (total <= k) {
            while (curr != null) {
                ListNode temp = curr;
                res[idx++] = temp;
                curr = curr.next;
                //disconnect the nodes
                temp.next = null;

            }
        } else {
            //when total nodes is greater than k, then perSize will tell how many minimum nodes has to go
            int perSize = total / k;
            //rem will tell how many index will get 1 extra
            int rem = total % k;

            while (k > 0) {

                ListNode dummy = new ListNode(-1), prev = dummy;
                dummy.next = curr;

                int i = 0;
                //equally divide the node
                while (i < perSize) {
                    prev = curr;
                    curr = curr.next;
                    i++;
                }

                //rem will add 1 extra
                if(rem>0){
                    prev = curr;
                    curr = curr.next;
                    rem--;
                }
                //disconnect the nodes
                prev.next = null;
                res[idx++] = dummy.next;

                k--;
            }

        }
        return res;
    }
}

class SolutionBetter {
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] res = new ListNode[k];

        // 1) count total nodes
        int total = 0;
        for (ListNode p = head; p != null; p = p.next) total++;

        // 2) base size per part and how many get an extra
        //When total is less then k base is zero
        int base = total / k;
        int rem  = total % k; // first 'rem' parts get one extra node

        // 3) cut parts
        ListNode curr = head;
        for (int i = 0; i < k; i++) {
            //i< rem will make sure to assign the extra 1 properly
            int thisLen = base + (i < rem ? 1 : 0);
            if (thisLen == 0) {
                res[i] = null; // more parts than nodes
                continue;
            }

            res[i] = curr; // head of this part

            // advance to the last node of this part
            for (int j = 1; j < thisLen; j++) {
                curr = curr.next;
            }

            // cut and move to next part
            ListNode next = curr.next;
            curr.next = null;
            curr = next;
        }
        return res;
    }
}
