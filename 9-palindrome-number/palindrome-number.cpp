class Solution {
public:
    bool isPalindrome(int x) {
        // Step 1: Negative numbers are not palindrome
        if (x < 0) return false;

        int original = x;
        long reversed = 0;

        // Step 2: Reverse the number
        while (x > 0) {
            int digit = x % 10;
            reversed = reversed * 10 + digit;
            x /= 10;
        }

        // Step 3: Check if reversed == original
        return reversed == original;
    }
};
