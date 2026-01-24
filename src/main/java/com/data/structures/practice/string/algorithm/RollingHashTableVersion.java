package com.data.structures.practice.string.algorithm;

import java.util.*;
public class RollingHashTableVersion {
}
// Helper to do O(1) palindrome checks using rolling hashes
class RollingPalindromeHash {
    private final int n;
    private final long base1 = 29L;
    private final long base2 = 31L;
    private final long MOD1  = 1_000_000_007L;
    private final long MOD2  = 1_000_000_009L;

    // prefix hashes for original string
    private final long[] H1;
    private final long[] H2;
    // prefix hashes for reversed string
    private final long[] RH1;
    private final long[] RH2;
    // powers of bases
    private final long[] P1;
    private final long[] P2;

    public RollingPalindromeHash(String s) {
        this.n = s.length();
        this.H1 = new long[n + 1];
        this.H2 = new long[n + 1];
        this.RH1 = new long[n + 1];
        this.RH2 = new long[n + 1];
        this.P1 = new long[n + 1];
        this.P2 = new long[n + 1];

        String rev = new StringBuilder(s).reverse().toString();

        // precompute base powers
        P1[0] = 1;
        P2[0] = 1;
        for (int i = 1; i <= n; i++) {
            P1[i] = (P1[i - 1] * base1) % MOD1;
            P2[i] = (P2[i - 1] * base2) % MOD2;
        }

        // precompute prefix hashes for s and rev(s)
        for (int i = 1; i <= n; i++) {
            int cf = s.charAt(i - 1);      // char in original
            int cr = rev.charAt(i - 1);    // char in reversed

            H1[i]  = (H1[i - 1] * base1 + cf) % MOD1;
            H2[i]  = (H2[i - 1] * base2 + cf) % MOD2;

            RH1[i] = (RH1[i - 1] * base1 + cr) % MOD1;
            RH2[i] = (RH2[i - 1] * base2 + cr) % MOD2;
        }
    }

    // get forward hash of s[l..r], 0-based, inclusive
    private long getForwardHash1(int l, int r) {
        int len = r - l + 1;
        long res = (H1[r + 1] - (H1[l] * P1[len]) % MOD1 + MOD1) % MOD1;
        return res;
    }

    private long getForwardHash2(int l, int r) {
        int len = r - l + 1;
        long res = (H2[r + 1] - (H2[l] * P2[len]) % MOD2 + MOD2) % MOD2;
        return res;
    }

    // get backward hash of s[l..r] using hashes of reversed string
    private long getBackwardHash1(int l, int r) {
        // in reversed string, this maps to indices [rl..rr]
        int rl = n - 1 - r;  // 0-based
        int rr = n - 1 - l;
        int len = rr - rl + 1;
        long res = (RH1[rr + 1] - (RH1[rl] * P1[len]) % MOD1 + MOD1) % MOD1;
        return res;
    }

    private long getBackwardHash2(int l, int r) {
        int rl = n - 1 - r;
        int rr = n - 1 - l;
        int len = rr - rl + 1;
        long res = (RH2[rr + 1] - (RH2[rl] * P2[len]) % MOD2 + MOD2) % MOD2;
        return res;
    }

    // O(1) double-hash palindrome check for s[l..r]
    public boolean isPalindrome(int l, int r) {
        if (l < 0 || r >= n || l > r) return false;

        long f1 = getForwardHash1(l, r);
        long f2 = getForwardHash2(l, r);
        long b1 = getBackwardHash1(l, r);
        long b2 = getBackwardHash2(l, r);

        return (f1 == b1) && (f2 == b2);
    }
}
class SolutionRollingVersion {
    List<List<String>> res;
    List<String> path;
    int n;
    RollingPalindromeHash palHash;

    public List<List<String>> partition(String s) {
        n = s.length();
        res = new ArrayList<>();
        path = new ArrayList<>();
        palHash = new RollingPalindromeHash(s);

        backtrack(s, 0);
        return res;
    }

    private void backtrack(String s, int idx) {
        // if we consumed entire string, current path is one valid partition
        if (idx == n) {
            res.add(new ArrayList<>(path));
            return;
        }

        // try all possible end positions for next palindrome piece
        for (int end = idx; end < n; end++) {
            // check s[idx..end] in O(1) using rolling palindrome hash
            if (!palHash.isPalindrome(idx, end)) continue;

            // choose this palindrome substring
            path.add(s.substring(idx, end + 1));

            // explore further partitions from end + 1
            backtrack(s, end + 1);

            // undo choice (backtrack)
            path.remove(path.size() - 1);
        }
    }
}
