package com.data.structures.practice.string.problems;

import java.util.*;
public class LongestDuplicate {
}
class SolutionLongestDuplicate {
    // Length of the input string, cached so helper doesn't need it as a parameter
    int n;

    // Bases used for polynomial rolling hash (two different bases for double hashing)
    static final long base1 = 27L;
    static final long base2 = 29L;

    // Large prime moduli used to keep hash values bounded and reduce collisions
    static final long MOD1 = 1_000_000_007L;
    static final long MOD2 = 1_000_000_009L;

    public String longestDupSubstring(String s) {
        // Store string length in an instance field for use in findDuplicate()
        n = s.length();

        // We binary search on the length of the duplicate substring.
        // Invariant: we search in [start, end)
        int start = 1;     // 0-length substring is meaningless, so start from 1
        int end = n;       // maximum possible duplicate length is < n, but using n as exclusive upper bound is fine

        // This will store the best (longest) duplicate substring found so far
        String ans = "";

        // Standard binary search pattern on the "length" domain
        // Predicate: "Does there exist a duplicate substring of length mid?"
        while (start < end) {
            // Midpoint length to test
            int mid = (start + end) / 2;

            // Try to find any duplicate substring of length mid
            // If none exists, findDuplicate returns ""
            String temp = findDuplicate(s, mid);

            if (!temp.equals("")) {
                // We found at least one duplicate substring of length mid.
                // This means all lengths <= mid also have duplicates (monotonic property),
                // so mid is a valid candidate.
                ans = temp;         // Update best answer (we want the longest, and mid >= previous)
                start = mid + 1;    // Try to see if there is a longer length that still has duplicates
            } else {
                // No duplicate substring of length mid exists,
                // so all lengths > mid will also fail (by monotonicity).
                // Hence, shrink the search space to smaller lengths.
                end = mid;
            }
        }

        // After the loop, ans holds the longest duplicate substring we saw
        return ans;
    }

    /**
     * Tries to find any duplicate substring of fixed length 'len' using rolling hash.
     * Returns the first such substring found, or "" if none exists.
     */
    public String findDuplicate(String s, int len) {
        // Edge-case guard: length 0 is not meaningful for this problem.
        if (len == 0) return "";

        // r is the index of the character that is just outside the current window.
        // Our first window is [0, len-1], so we set r = len (the next character index).
        int r = len;

        // maxPow1 will eventually hold base1^(len-1) % MOD1.
        // maxPow2 will hold base2^(len-1) % MOD2.
        // They represent the "highest place" in the polynomial hash, used to remove the leftmost character.
        long maxPow1 = 1;
        long maxPow2 = 1;

        // Initialize rolling hashes with the first character of the string.
        // These are hashes for the current window.
        long hash1 = s.charAt(0);
        long hash2 = s.charAt(0);

        // Precompute base^(len-1) for both hashes:
        // For a window [i..i+len-1], its hash is:
        //   c0 * base^(len-1) + c1 * base^(len-2) + ... + c(len-1) * base^0
        // So base^(len-1) corresponds to the weight of the leftmost character.
        for (int i = 0; i < len - 1; i++) {
            maxPow1 = (maxPow1 * base1) % MOD1;
            maxPow2 = (maxPow2 * base2) % MOD2;
        }

        // Now, build the full hash for the first window: s[0..len-1]
        for (int i = 1; i < len; i++) {
            int c = s.charAt(i);             // current character value

            // Polynomial rolling hash update:
            // hash = (hash * base + c) % MOD
            hash1 = (hash1 * base1 + c) % MOD1;
            hash2 = (hash2 * base2 + c) % MOD2;
        }

        // We will store all hashes of windows of length 'len' that we've seen so far.
        // To reduce collision risk, we use a *combined* 64-bit key from the two hashes.
        Set<Long> seen = new HashSet<>();

        // Combine the two 32-ish-bit hashes into one 64-bit number:
        // - Shift hash1 into the high 32 bits.
        // - XOR hash2 into the low 32 bits.
        // Both MOD1 and MOD2 are < 2^31, so they fit comfortably in this packing.
        seen.add((hash1 << 32) ^ hash2);

        // Slide the window of length 'len' across the string.
        // Current window is always [r-len, r-1], and next character to include is at index r.
        while (r < n) {
            // Character leaving the window from the left side:
            int c = s.charAt(r - len);

            // Remove its contribution from both hashes.
            // Original polynomial form:
            // hash = c0 * base^(len-1) + c1 * base^(len-2) + ... + c(len-1)
            //
            // When removing c0:
            // hashWithoutLeft = hash - c0 * base^(len-1)
            //
            // We add MOD before taking % to avoid negative values due to subtraction.
            hash1 = (hash1 - (c * maxPow1) % MOD1 + MOD1) % MOD1;
            hash2 = (hash2 - (c * maxPow2) % MOD2 + MOD2) % MOD2;

            // Character entering the window from the right side:
            int c1 = s.charAt(r);

            // Shift window: multiply current hash by base (shift left in "polynomial space"),
            // then add the new character, then mod.
            hash1 = (hash1 * base1 + c1) % MOD1;
            hash2 = (hash2 * base2 + c1) % MOD2;

            // Combine both hashes again into a single 64-bit key.
            long newHash = (hash1 << 32) ^ hash2;

            // If we've seen this key before, we found a duplicate substring of length 'len'.
            if (seen.contains(newHash)) {
                // Current window is [r-len+1, r] inclusive → substring end index is r+1 (exclusive)
                return s.substring(r - len + 1, r + 1);
            } else {
                // Otherwise, record this hash and keep sliding
                seen.add(newHash);
            }

            // Move the right pointer to slide the window by 1
            r++;
        }

        // If we finish sliding and never see the same hash twice,
        // then there is no duplicated substring of this length.
        return "";
    }
}
