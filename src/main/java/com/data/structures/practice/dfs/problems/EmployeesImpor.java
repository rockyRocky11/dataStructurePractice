package com.data.structures.practice.dfs.problems;


import java.util.*;
public class EmployeesImpor {
}
class Employee {
    public int id;
    public int importance;
    public List<Integer> subordinates;
}
class Solution {
    public int getImportance(List<Employee> employees, int id) {
        Map<Integer, Employee> idx = new HashMap<>(employees.size() * 2);
        for (Employee e : employees) idx.put(e.id, e);
        return dfs(id, idx);
    }

    private int dfs(int id, Map<Integer, Employee> idx) {
        Employee e = idx.get(id);
        if (e == null) return 0;
        int sum = e.importance;
        for (int subId : e.subordinates) sum += dfs(subId, idx);
        return sum;
    }
}
/*
// Definition for Employee.
class Employee {
    public int id;
    public int importance;
    public List<Integer> subordinates;
};
*/

class SolutionDFS {
    Employee[] ls;

    public int getImportance(List<Employee> employees, int id) {
        ls = new Employee[2001];
        Employee emp = null;
        for (Employee e : employees)
            ls[e.id] = e;
        return dfs(ls[id]);
    }

    public int dfs(Employee emp){
        if(emp == null)return 0;
        int tot=emp.importance;
        for(int id: emp.subordinates){
            tot+=dfs(ls[id]);
        }
        return tot;
    }
}

class SolutionIterative {
    public int getImportance(List<Employee> employees, int id) {
        Map<Integer, Employee> idx = new HashMap<>(employees.size() * 2);
        for (Employee e : employees) idx.put(e.id, e);

        int total = 0;
        Deque<Integer> st = new ArrayDeque<>();
        st.push(id);
        while (!st.isEmpty()) {
            Employee e = idx.get(st.pop());
            if (e == null) continue;
            total += e.importance;
            for (int sub : e.subordinates) st.push(sub);
        }
        return total;
    }
}
