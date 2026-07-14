class Solution {
    public long countSubarrays(int[] nums, long k) {

        int left = 0;
        long sum = 0;
        long count = 0;

        for (int right = 0; right < nums.length; right++) {

            // Add current element to the window
            sum += nums[right];

            // Shrink the window until the score becomes valid
            while (sum * (right - left + 1) >= k) {
                sum -= nums[left];
                left++;
            }

            // All subarrays ending at 'right' are valid
            count += (right - left + 1);
        }

        return count;
    }
}