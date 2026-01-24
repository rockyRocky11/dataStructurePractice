package com.data.structures.practice.stack.problems;

import java.util.*;
public class PathSimplify {
}
class SolutionPathSimplify {
    public String simplifyPath(String path) {

        Deque<String> dq = new ArrayDeque<>();
        int n = path.length();
        for (int i = 0; i < n; i++) {
            //System.out.println(dq);
            if (path.charAt(i) == '/')
                continue;
            StringBuilder sb = new StringBuilder();

            int dotCount = 0;
            while (i < n && path.charAt(i) != '/') {
                sb.append(path.charAt(i));
                if (path.charAt(i) == '.')
                    dotCount++;
                i++;
            }
            if (dotCount > 0 && sb.toString().length() != dotCount)
                dotCount = 0;
            //System.out.println(dotCount+" "+sb.toString());
            if (dotCount == 0 || dotCount > 2) {
                dq.addLast(sb.toString());
            } else if (dotCount == 2 && !dq.isEmpty()) {
                dq.pollLast();
            }
        }
        StringBuilder ans = new StringBuilder();
        ans.append("/");
        while (!dq.isEmpty()) {
            ans.append(dq.pollFirst());
            if (!dq.isEmpty())
                ans.append("/");
        }
        return ans.toString();
    }
}

// i == / &&  i+1==n
//dq.peek == / && i==/
// dotCount == 1 && i == . && (i+1 == n || i+1 != .)

// i == / continue
//String s
//while( i != /)
//if( i  == .) dotCOunt++
//if(dotCOunt == 0 || dotCOunt >2)dq.push
//else if(dotCOunt ==2 && !dq.isEmpty())dq.pop

//sb.append(/)
//dq.isEmpty()
//Sring s = dq.pop();
//sb.append(s)
//!dq.isEmpty() sb.append(/)