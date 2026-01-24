package com.data.structures.practice.hashtable.problems;

import java.util.*;
public class RandomizedSet {
}
class SolutionRandomizedSet {

    Map<Integer, Integer> pos;
    List<Integer> arr;
    Random rand;

    public SolutionRandomizedSet() {
        pos = new HashMap<>();
        arr = new ArrayList<>();
        rand = new Random();
    }

    public boolean insert(int val) {
        if (pos.containsKey(val))
            return false;
        pos.put(val, arr.size());
        arr.add(val);
        return true;
    }

    public boolean remove(int val) {
        if (!pos.containsKey(val))
            return false;

        //swap with the last idx, so the array size can be used to set bounds for the random generator
        int lastIndex = arr.size() - 1;
        int lastVal = arr.get(lastIndex);

        int removeIndex = pos.get(val);
        arr.set(removeIndex, lastVal);
        pos.put(lastVal, removeIndex);

        pos.remove(val);
        arr.remove(lastIndex);
        return true;
    }

    public int getRandom() {

        int randomInt = rand.nextInt(arr.size());
        return arr.get(randomInt);
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */