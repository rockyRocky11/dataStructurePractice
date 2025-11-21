package com.data.structures.practice.linkedList.problems;

import java.util.*;


public class CopyRandomList {

    //O(n) time, O(1) extra space for the map.
    public  class SolutionUsingInterleaving {
        public Node copyRandomList(Node head) {
            //Interleaving original and its copy
            for(Node curr= head;curr!= null;){
                Node copy = new Node(curr.val);
                copy.next = curr.next; //copying orinal next to new node next--linking front
                curr.next = copy; //linking the new copy to the front of curr
                curr = copy.next; //move curr forward
            }

            //Add random to the  copies
            for(Node curr=head;curr!=null;curr= curr.next.next){
                Node copy = curr.next;
                copy.random = curr.random != null?curr.random.next:null;
            }

            //unweave the nodes;
            Node dummy = new Node(-1) ,tail =dummy;
            for(Node curr=head;curr != null;){
                Node copy = curr.next;
                curr.next = copy.next;//removing the copy link
                tail.next = copy;
                tail = copy;
                curr = curr.next;
            }
            return dummy.next;
        }


    }

    //O(n) time, O(n)+ stack extra space for the map.
    class Solution {
        Map<Node, Node> map;
        public Node copyRandomList(Node head) {
            map = new HashMap<>();
            return rec(head);
        }

        public Node rec(Node head) {
            if (head == null) return head;               // base case
            if (map.containsKey(head)) return map.get(head); // handles cycles / revisits

            Node newHead = new Node(head.val);           // create clone
            map.put(head, newHead);                      // memoize before recursing
            newHead.next = rec(head.next);               // clone next chain
            newHead.random = rec(head.random);           // clone random chain
            return newHead;
        }
    }


    //O(n) time, O(n) extra space for the map.
    public class SolutionTwoPassHashMap{
        public Node copyRandomList(Node head) {
            if (head == null) return null;

            Map<Node, Node> map = new HashMap<>();
            // Pass 1: clone nodes and next pointers
            Node curr = head, prevCopy = null;
            while (curr != null) {
                Node copy = new Node(curr.val);
                map.put(curr, copy);
                if (prevCopy != null) prevCopy.next = copy;
                prevCopy = copy;
                curr = curr.next;
            }
            // Pass 2: assign random pointers
            curr = head;
            while (curr != null) {
                Node copy = map.get(curr);
                copy.random = map.get(curr.random); // null-safe: map.get(null) is null
                curr = curr.next;
            }
            return map.get(head);
        }

    }



}
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}

