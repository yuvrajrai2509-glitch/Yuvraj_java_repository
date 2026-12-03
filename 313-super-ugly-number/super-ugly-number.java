import java.util.Arrays;

class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        int[] dp = new int[n];
        dp[0] = 1;

        int k = primes.length;
        int[] pointers = new int[k];
        long[] nextMultiples = new long[k]; // long prevents integer overflow

        for (int j = 0; j < k; j++) {
            nextMultiples[j] = primes[j];
        }

        for (int i = 1; i < n; i++) {
            long minVal = Long.MAX_VALUE;
            for (int j = 0; j < k; j++) {
                if (nextMultiples[j] < minVal) {
                    minVal = nextMultiples[j];
                }
            }

            dp[i] = (int) minVal;

            // Advance pointers for all primes that produced minVal to skip duplicates
            for (int j = 0; j < k; j++) {
                if (nextMultiples[j] == minVal) {
                    pointers[j]++;
                    nextMultiples[j] = (long) primes[j] * dp[pointers[j]];
                }
            }
        }

        return dp[n - 1];
    }
}
