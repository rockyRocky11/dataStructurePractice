package com.data.structures.practice.string.problems;

public class ShortestPalindome {
}

class SolutionShortestPalindome {

    // Time:  O(n)
    // Space: O(1) extra (ignoring the result string)
    public String shortestPalindrome(String s) {
        // Empty or single-character strings are already palindromes
        if (s.isEmpty()) return s;

        // Two different hash configurations (double hashing to reduce collision probability)
        final long MOD  = 1_000_000_007L;
        final long MOD1 = 1_000_000_009L;
        final int  BASE  = 29;
        final int  BASE1 = 31;

        int n = s.length();

        // Longest palindromic prefix ends at index 'max'
        int max = 0;

        // Forward and "reverse" hashes for the prefix s[0..i]
        long prefix  = 0; // forward hash under MOD
        long suffix  = 0; // reverse hash under MOD
        long pow     = 1; // current power for reverse hash under MOD

        long prefix1 = 0; // forward hash under MOD1
        long suffix1 = 0; // reverse hash under MOD1
        long pow1    = 1; // current power for reverse hash under MOD1

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i);

            // Forward hash: H_f(i) = H_f(i-1) * BASE + c
            prefix = (prefix * BASE + c) % MOD;

            // Reverse hash: H_r(i) = H_r(i-1) + c * BASE^i
            // So after reading s[0..i], suffix is the hash of reverse(s[0..i])
            suffix = (suffix + (c * pow) % MOD) % MOD;

            // Same idea for the second hash
            prefix1 = (prefix1 * BASE1 + c) % MOD1;
            suffix1 = (suffix1 + (c * pow1) % MOD1) % MOD1;

            // Combine the two hashes into 64 bits
            long forwardPair = (prefix << 32) ^ prefix1;
            long reversePair = (suffix << 32) ^ suffix1;

            // If combined hashes match, s[0..i] is very likely a palindrome
            if (forwardPair == reversePair) {
                max = i;
            }

            // Increase powers (modded to avoid overflow)
            pow = (pow * BASE) % MOD;
            pow1 = (pow1 * BASE1) % MOD1;
        }

        // max is the last index of the longest palindromic prefix
        String tail = s.substring(max + 1);         // the part we must mirror
        StringBuilder add = new StringBuilder(tail).reverse();

        // Prepend reversed tail to original string to get the shortest palindrome
        return add.append(s).toString();
    }
}
