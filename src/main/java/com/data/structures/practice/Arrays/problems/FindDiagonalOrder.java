package com.data.structures.practice.Arrays.problems;

import java.util.*;
public class FindDiagonalOrder {
}
class SolutionFindDiagonalOrder {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {

        int maxCol = Integer.MIN_VALUE;
        for (List<Integer> l : nums) {
            maxCol = Math.max(maxCol, l.size());
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < nums.size(); i++) {
            int tempi = i;
            int j = 0;
            while (tempi >= 0) {
                if (j < nums.get(tempi).size()) {
                    list.add(nums.get(tempi).get(j));
                }
                tempi--;
                j++;
            }
        }
        for (int j = 1; j < maxCol; j++) {
            int i = nums.size() - 1;
            int tempj = j;
            while (i >= 0) {
                if (tempj < nums.get(i).size()) {
                    list.add(nums.get(i).get(tempj));
                }
                i--;
                tempj++;
            }
        }
        return list.stream().mapToInt(i -> i).toArray();
    }
}

/*group by diagonal index d = i + j in O(N) (N = total elements), then flatten. If you iterate rows from bottom to top, you don’t need to reverse per diagonal.*/
class SolutionOptimal {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {

        //d = i+j
        int total =0;
        List<List<Integer>> dia = new ArrayList<>();
        for (int i = nums.size() - 1; i >= 0; i--) {//in  reverse otherwise you have reverse the resulting diagonal
            List<Integer> row = nums.get(i);
            total+=row.size();
            for (int j = 0; j < row.size(); j++) {
                int d = i + j;
                while (dia.size() <= d)
                    dia.add(new ArrayList<>());
                dia.get(d).add(row.get(j));
            }
        }

        int[] res = new int[total];
        int idx=0;
        for(List<Integer> l: dia){
            for(Integer n: l)res[idx++]=n;
        }
        return res;
    }
}

