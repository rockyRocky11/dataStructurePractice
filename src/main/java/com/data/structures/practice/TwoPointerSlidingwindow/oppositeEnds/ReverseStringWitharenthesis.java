package com.data.structures.practice.TwoPointerSlidingwindow.oppositeEnds;

import java.util.ArrayDeque;

public class ReverseStringWitharenthesis {
}

//Time n^2
class SolutionStringReverse {
    public String reverseParentheses(String s) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        char[] arr = s.toCharArray();
        int n = s.length();
        boolean[] brack = new boolean[n];
        for(int  i=0;i<n;i++){
            if(arr[i]=='('){
                stack.offerLast(i);
            }else if(arr[i]==')'){

                int l= stack.pollLast()+1;
                int r= i-1;
                while(l<r){
                    char c = arr[l];
                    arr[l]=arr[r];
                    arr[r] =c;
                    l++;
                    r--;
                }
            }
        }
        for(int i=0;i<n;i++){
            if(arr[i] =='(' || arr[i] ==  ')')
                brack[i]=true;
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<n;i++){
            if(brack[i])continue;
            sb.append(arr[i]);
        }
        return sb.toString();
    }
}

class SolutionStringBuilder {
    public String reverseParentheses(String s) {
        ArrayDeque<StringBuilder> stack = new ArrayDeque<>();
        stack.push(new StringBuilder());
        for(int i=0;i<s.length();i++){
            char c= s.charAt(i);
            if(c=='('){
                stack.push(new StringBuilder());
            }else if(c==')'){
                StringBuilder temp = stack.pop();
                temp.reverse();
                stack.peek().append(temp);
            }else{
                stack.peek().append(c);
            }
        }
        return stack.pop().toString();
    }
}