class Solution {
    long MOD = 1000000007;

    public int countGoodNumbers(long n) {

        long even = (n + 1) / 2;
        long odd = n / 2;

        long ans = power(5, even);
        ans = (ans * power(4, odd)) % MOD;

        return (int) ans;
    }

    long power(long a, long n) {

        long ans = 1;

        while (n > 0) {

            if (n % 2 == 1) {
                ans = (ans * a) % MOD;
            }

            a = (a * a) % MOD;
            n = n / 2;
        }

        return ans;
    }
}