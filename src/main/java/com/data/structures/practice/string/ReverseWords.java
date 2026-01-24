package com.data.structures.practice.string;

public class ReverseWords {

    public String reverseWords(String s) {

        // Split the string by one or more spaces
        String[] arr = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = arr.length - 1; i >= 0; i--) {
            //if (!arr[i].trim().equals("")) {
            sb.append(arr[i]);
            if (i != 0)
                sb.append(" ");
            // }
        }
        return sb.toString();
    }
}
