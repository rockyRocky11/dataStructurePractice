package com.data.structures.practice.linkedList.problems;

import java.util.Stack;

public class FlattenDoublyWIthChild {
}

class NodeF {
    public int val;
    public NodeF prev;
    public NodeF next;
    public NodeF child;

    public NodeF(int val){
        this.val = val;
    }
};

class SolutionF {
    public NodeF flatten(NodeF head) {

        NodeF prev = new NodeF(-1);
        prev.next = head;
        NodeF curr = prev.next;
        Stack<NodeF> s = new Stack<>();

        while (curr != null || !s.isEmpty()) {
            if (curr == null) {// Finished Traversing child
                curr = s.pop(); //Get the next NodeF before started traversing child from stack
                prev.next = curr; //prev has
                curr.prev = prev;
            } else if (curr.child != null) {// When  there is a child
                if (curr.next != null)
                    s.push(curr.next);
                curr.next = curr.child;
                curr.child.prev = curr;
                curr.child=null;
            }
            prev = curr;
            curr = curr.next;

        }

        return head;
    }
}