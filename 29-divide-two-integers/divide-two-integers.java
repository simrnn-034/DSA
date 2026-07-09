class Solution {
    public int divide(int dividend, int divisor) {
        // Edge case: overflow
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // Determine sign
        boolean sign = (dividend < 0) == (divisor < 0);

        // Convert to long to handle Integer.MIN_VALUE
        long n = Math.abs((long) dividend);
        long d = Math.abs((long) divisor);

        long quotient = 0;

        // Main logic using bit shifts
        while (n >= d) {
            int count = 0;

            // Find largest power of 2 such that (d * 2^count) <= n
            while (n >= (d << (count + 1))) {
                count++;
            }

            // Add the corresponding power of 2
            quotient += (1L << count);

            // Subtract the processed part
            n -= (d << count);
        }

        // Return with correct sign
        return sign ? (int) quotient : (int) -quotient;
    }
}