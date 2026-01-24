package com.data.structures.practice.string.algorithm;

import java.util.ArrayList;
import java.util.*;

public class RabinKarbRollingHash {
}

//Time: O(n)

//Memory: O(n)
class Solution {

    // LeetCode 187 solved using RABIN–KARP (DOUBLE ROLLING HASH)
    // ------------------------------------------------------------------
    // Why this is the BEST practice version:
    // - Uses polynomial rolling hash (true Rabin–Karp)
    // - Uses modulo arithmetic to avoid overflow
    // - Uses two independent hashes to prevent collisions
    // - Uses sliding window with correct base^(L-1) removal
    // - Uses combined 64-bit key for fast HashMap access
    // ------------------------------------------------------------------

    public List<String> findRepeatedDnaSequences(String s) {

        int n = s.length();
        int L = 10;                         // DNA sequences are length 10

        if (n < L)                          // cannot contain repeats
            return new ArrayList<>();

        // ------------------ ROLLING HASH PARAMETERS ------------------

        // Why base = 27 and 31?
        // -----------------------
        // 1) Base should be large enough to spread hash values.
        // 2) Should be different for the two hashes.
        // 3) Should NOT be too large or it overflows before modulo.
        //
        // 27 is commonly used because:
        //   - Alphabet size here is small (A/C/G/T = 4 letters)
        //   - 27 > 4, so characters won't collide in (hash * base + val)
        //
        // 31 is a classic base used in many string hashing problems.
        //
        // Both 27 and 31 give good hash dispersion and are safe.

        long base  = 27L;                   // base for hash 1
        long base1 = 31L;                   // base for hash 2


        // Why MOD = 1_000_000_007 ?
        // --------------------------
        // - It is a LARGE PRIME.
        // - Reduces collisions dramatically.
        // - Fits in 32-bit range.
        // - (hash * base) % MOD stays within long safely.
        //
        // Why two different MOD values?
        // - Prevents synchronized collisions between two hashes.
        // - Makes overall hash collision probability nearly zero.

        long MOD  = 1_000_000_007L;         // prime modulus for hash 1
        long MOD1 = 1_000_000_009L;         // prime modulus for hash 2


        // ------------------ PRECOMPUTE base^(L-1) ------------------
        // In Rabin–Karp, the leftmost char has weight base^(L-1).
        // When removing outgoing char, we subtract:
        //      outgoing * base^(L-1)
        //
        // So we compute it modulo MOD and MOD1.

        long power  = 1;                    // base^(L-1) % MOD
        long power1 = 1;                    // base1^(L-1) % MOD1

        for (int i = 0; i < L - 1; i++) {
            power  = (power  * base)  % MOD;
            power1 = (power1 * base1) % MOD1;
        }


        // ------------------ INITIAL HASH FOR FIRST WINDOW ------------------
        // Rolling hash polynomial:
        //
        // ORIGINAL RABIN–KARP FORMULA:
        //    h = s[i]*B^(L-1) + s[i+1]*B^(L-2) + ... + s[i+L-1]*B^0
        //
        // But computing powers explicitly causes overflow.
        // INSTEAD we use recurrence:
        //    h = (h * B + s[i]) % MOD
        //
        // Which produces the same polynomial result safely.

        long hash  = s.charAt(0);           // hash for first window (polynomial rolling)
        long hash1 = s.charAt(0);           // second hash using base1/MOD1

        for (int i = 1; i < L; i++) {
            hash  = (hash  * base  + s.charAt(i)) % MOD;
            hash1 = (hash1 * base1 + s.charAt(i)) % MOD1;
        }


        // ------------------ STORE FIRST HASH ------------------
        // Use combined 64-bit key:
        //
        //     (hash << 32) ^ hash1
        //
        // High 32 bits = hash
        // Low 32 bits  = hash1
        //
        // This pair uniquely identifies the substring.

        Map<Long, Integer> seen = new HashMap<>();
        long combined = (hash << 32) ^ hash1;
        seen.put(combined, 1);

        List<String> result = new ArrayList<>();


        // ------------------ SLIDING WINDOW ------------------
        // For window ending at index i:
        // window = s[i-L+1 .. i]

        for (int i = L; i < n; i++) {

            char out = s.charAt(i - L);     // character leaving the left side
            char in  = s.charAt(i);         // character entering the right side


            // ------------ STEP 1: REMOVE OUTGOING CHAR ------------
            //
            // h = h - out * base^(L-1)
            //
            // + MOD ensures no negative before final %.
            //
            // Example:
            //    Suppose h = a*B^9 + b*B^8 + ... + j
            //    Removing a:
            //       h' = h - a*B^9

            hash  = (hash  - (out * power)   % MOD  + MOD)  % MOD;
            hash1 = (hash1 - (out * power1) % MOD1 + MOD1) % MOD1;


            // ------------ STEP 2: SHIFT WINDOW (MULTIPLY BY BASE) ------------
            //
            // Equivalent to:
            //   h = (b*B^8 + c*B^7 + ... + j)*B
            //
            // Shifting window left one position.

            // ------------ STEP 3: ADD INCOMING CHAR ------------
            //
            // h = h * base + in
            // This corresponds to adding rightmost char with weight B^0.

            hash  = (hash  * base  + in) % MOD;
            hash1 = (hash1 * base1 + in) % MOD1;


            // ------------ COMBINE HASHES ------------
            long key = (hash << 32) ^ hash1;

            int count = seen.getOrDefault(key, 0);

            // If we saw this hash ONCE before → second occurrence → add to result
            if (count == 1) {
                result.add(s.substring(i - L + 1, i + 1));
            }

            // Increase count
            seen.put(key, count + 1);
        }

        return result;
    }
}
