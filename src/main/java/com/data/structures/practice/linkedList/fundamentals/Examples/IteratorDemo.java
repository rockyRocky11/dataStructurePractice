package com.data.structures.practice.linkedList.fundamentals.Examples;
import java.util.*;




class StoredEmployee {
    String name;
    int id;

    StoredEmployee(String name, int id) {
        this.name = name;
        this.id = id;
    }
    public String toString() {
        return name + " (" + id + ")";
    }
}

public class IteratorDemo {
    public static void main(String[] args) {
        LinkedList<StoredEmployee> list = new LinkedList<>();
        list.add(new StoredEmployee("Alice", 1));
        list.add(new StoredEmployee("Bob", 2));
        list.add(new StoredEmployee("Charlie", 3));

        // Using ListIterator
        ListIterator<StoredEmployee> iterator = list.listIterator();
        while (iterator.hasNext()) {
            StoredEmployee emp = iterator.next();
            System.out.println(emp);
        }
    }
}

