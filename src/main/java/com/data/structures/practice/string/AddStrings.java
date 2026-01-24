package com.data.structures.practice.string;

public class AddStrings {
}
class SolutionAddStrings {

    /*Complexity:
        Time: O(n), where n = max(len(num1), len(num2)). Each digit processed once; reverse is linear.

        Space: O(n) for the output buffer (and reverse).*/

    public String addStrings(String num1, String num2) {

        char[] ch1 = num1.toCharArray();
        char[] ch2 = num2.toCharArray();
        StringBuilder sb = new StringBuilder();

        int i = ch1.length - 1;
        int j = ch2.length - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry>0) {
            int d1=i>=0?ch1[i]-'0':0;
            int d2=j>=0?ch2[j]-'0':0;
            int sum = d1+d2+carry;
            carry=sum/10;
            sb.append((sum%10));
            i--;
            j--;
        }

        return sb.reverse().toString();
    }
}