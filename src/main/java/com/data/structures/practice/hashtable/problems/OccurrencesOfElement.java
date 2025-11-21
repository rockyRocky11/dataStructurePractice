package com.data.structures.practice.hashtable.problems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class OccurrencesOfElement {
}
class SolutionOccurrencesOfElement {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        for(int  i=0;i<nums.length;i++){
            map.computeIfAbsent(nums[i], k->new ArrayList<>()).add(i);
        }
        int[] res = new int[queries.length];
        for(int i=0;i< queries.length;i++){
            int idx=queries[i]-1;
            // System.out.println(map.get(x).size()+" "+idx);
            if(!map.containsKey(x) || map.get(x).size()<=idx){
                res[i]=-1;
            }else{
                res[i]=map.get(x).get(idx);
            }
        }
        return res;
    }
}

class SolutionOccurrencesOfElementWithList {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        List<Integer> indcies = new ArrayList<>();
        for(int  i=0;i<nums.length;i++){
            if(nums[i]==x)
                indcies.add(i);
        }
        int[] res = new int[queries.length];
        for(int i=0;i< queries.length;i++){
            int idx=queries[i]-1;
            // System.out.println(map.get(x).size()+" "+idx);
            if(indcies.size()<=idx){
                res[i]=-1;
            }else{
                res[i]=indcies.get(idx);
            }
        }
        return res;
    }
}