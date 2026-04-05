class Solution {
    public int[] plusOne(int[] digits) {
        
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;      // no carry, just increment and done
                return digits;
            }
            digits[i] = 0;        // was 9 → becomes 0, carry continues
        }

        // All digits were 9 → e.g [9,9,9] → [1,0,0,0]
        int[] result = new int[digits.length + 1];
        result[0] = 1;            // rest are already 0
        return result;
    }
}