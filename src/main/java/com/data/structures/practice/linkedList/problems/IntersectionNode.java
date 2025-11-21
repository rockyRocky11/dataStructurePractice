package com.data.structures.practice.linkedList.problems;

import java.util.HashSet;
import java.util.Set;

public class IntersectionNode {
}

 class SolutionHashSet {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        Set<ListNode> a = new HashSet<>();
        ListNode curr = headA;
        while(curr != null){
            a.add(curr);
            curr = curr.next;
        }

        curr = headB;
        while(curr != null){
            if(a.contains(curr))return curr;
            curr = curr.next;
        }
        return null;
    }
}

 class SolutionTwoPOinter {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {


        ListNode p = headA;
        ListNode q = headB;
        // After at most m+n steps, either they meet at intersection or both are null
        while(p != q){
            p = p==null?headA: p.next;
            q = q==null?headB: q.next;
        }
        // either intersection node or null
        return p;
    }
}
