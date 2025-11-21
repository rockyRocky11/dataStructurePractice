package com.data.structures.practice.linkedList.problems;

public class BrowsingHistory {
}

class BrowserHistory {

    private Node curr; // current page

    public BrowserHistory(String homepage) {
        curr = new Node(homepage);
    }

    // Visit a new page: discard all forward history, append new, move curr
    public void visit(String url) {
        // explicitly sever forward chain (clarity + better GC)
        if (curr.next != null) {
            curr.next.prev = null; // break back link from the first forward node
            curr.next = null;      // drop forward chain
        }
        Node nn = new Node(url);
        nn.prev = curr;
        curr.next = nn;
        curr = nn;
    }

    // Move back up to 'steps' times (stop at earliest page)
    public String back(int steps) {
        while (steps > 0 && curr.prev != null) {
            curr = curr.prev;
            steps--;
        }
        return curr.url;
    }

    // Move forward up to 'steps' times (stop at latest page)
    public String forward(int steps) {
        while (steps > 0 && curr.next != null) {
            curr = curr.next;
            steps--;
        }
        return curr.url;
    }

    // Doubly linked list node
    private static class Node {
        String url;
        Node next, prev;
        Node(String url) { this.url = url; }
    }
}

