package com.data.structures.practice.string;


import java.util.Arrays;

public class StringReverse {
    public static void main(String[] args) {
        char[] s = {'h','e','l','l','o'};
        reverseString(s);
       System.out.println(Arrays.toString(s));
    }

    public static void reverseString(char[] s) {
        int start =0;
        int end =s.length-1;

        while(start<end){

            char temp =s[start];
            s[start] = s[end];
            s[end] = temp;
            start++;
            end--;
        }

    }

    //Be careful on using () also cast it with char
    public void reverseStringUsingXor(char[] s) {
        int start = 0;
        int end = s.length - 1;

        while (start < end) {

            //char temp =s[start];
            s[start] = (char) (s[start] ^ s[end]);
            s[end] = (char) (s[start] ^ s[end]);
            s[start] = (char) (s[start] ^ s[end]);
            start++;
            end--;
        }
    }
}
