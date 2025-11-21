package com.data.structures.practice.linkedList.fundamentals.Examples;

import java.util.*;

public class DemoRemove {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");

        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            String value = iterator.next();
            if (value.equals("B")) {
                iterator.remove(); // ✅ safe removal
            }
        }

        System.out.println(list); // [A, C]
    }
}

