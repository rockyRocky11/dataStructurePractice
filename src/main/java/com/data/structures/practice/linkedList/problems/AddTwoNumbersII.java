package com.data.structures.practice.linkedList.problems;

import java.util.ArrayDeque;

public class AddTwoNumbersII {
}

  //Definition for singly-linked list.
   class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ArrayDeque<Integer> s1 = new ArrayDeque<>();
        while(l1 != null){
            s1.addLast(l1.val);
            l1 = l1.next;
        }
        ArrayDeque<Integer> s2 = new ArrayDeque<>();
        while(l2 != null){
            s2.addLast(l2.val);
            l2 = l2.next;
        }
        int carry=0;
        ListNode  reverse =null;
        while(!s1.isEmpty() || !s2.isEmpty() || carry>0){
            int sum = (!s1.isEmpty()?s1.pollLast():0) + (!s2.isEmpty()?s2.pollLast():0) + carry;
            //System.out.println(sum+" "+(sum%10)+" "+(sum/10));
            ListNode temp = new ListNode(sum%10);
            temp.next = reverse;
            reverse = temp;
            carry = sum/10;
        }
        return reverse;
    }
}