package com.data.structures.practice.linkedList.problems;

public class StockSpan {
}
class StockSpanner {

    NodeStack head;
    int size;

    public StockSpanner() {
        head = new NodeStack(Integer.MAX_VALUE, 1);
        size = 0;

    }

    public int next(int price) {
        int span=1;
        NodeStack curr = head;
        System.out.println("price "+price);
        while(curr != null && curr.val<=price){
            System.out.println(curr.val);
            span+=curr.span;
            curr = curr.prev;
        }
        NodeStack newNode = new NodeStack(price, span);
        newNode.prev=curr;
        head = newNode;
        return span;
    }
}

class NodeStack{
    int val;
    int span;
    NodeStack prev;
    public NodeStack(int val, int span){
        this.val = val;
        this.span = span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */