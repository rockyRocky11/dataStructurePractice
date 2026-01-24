package com.data.structures.practice.stack.problems;

import java.util.ArrayDeque;
import java.util.Deque;

public class DecodeString {
}

class SolutionMyVersion {
    public String decodeString(String s) {
        int n = s.length();
        Deque<String> dq = new ArrayDeque<>();
        int num = 0;
        int mul = 1;
        int open = 0;
        int i = n - 1;
        while (i >= 0) {

            //System.out.println(s.charAt(i));

            if (s.charAt(i) == ']') {
                dq.addLast("]");
                i--;
                //  System.out.println("1");
            } else if (i >= 0 && (s.charAt(i) >= 'a' && s.charAt(i) <= 'z')) {
                // System.out.println("2");
                StringBuilder sb = new StringBuilder();

                while (i >= 0 && (s.charAt(i) >= 'a' && s.charAt(i) <= 'z')) {
                    sb.append(s.charAt(i));
                    i--;
                }
                dq.addLast(sb.reverse().toString());
                // System.out.println(dq.peekLast());
            } else if (s.charAt(i) == '[') {
                // System.out.println("3");
                StringBuilder sb3 = new StringBuilder();
                while (!dq.isEmpty() && !dq.peekLast().equals("]")) {
                    sb3.append(dq.pollLast());
                }
                dq.pollLast();
                dq.addLast(sb3.toString());
                i--;
            } else {
                // System.out.println("4");
                while (i >= 0 && (s.charAt(i) >= '0' && s.charAt(i) <= '9')) {
                    num = num + (s.charAt(i) - '0') * mul;
                    mul *= 10;
                    i--;
                }
                if (num > 0 && !dq.isEmpty()) {

                    String s1 = dq.pollLast();
                    StringBuilder sb2 = new StringBuilder(s1);
                    num--;
                    while (num > 0) {
                        sb2.append(s1);
                        num--;
                    }
                    mul = 1;
                    dq.addLast(sb2.toString());
                }
            }
            //System.out.println("dq "+dq);
        }
        StringBuilder sb1 = new StringBuilder();

        while (!dq.isEmpty()) {
            sb1.append(dq.pollLast());
        }
        return sb1.toString();
    }
}

//if( i == ] || i == [ )
// sb not empty add to dq
// if ( i between '0' and '9')
//num = num*10 +i
//if(num>0 dq. not empty)
//sb = new sb(dq.pop)
// iterate num times s into sb
//else
// ab.append(i)