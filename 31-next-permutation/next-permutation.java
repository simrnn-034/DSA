import java.util.Collections;
import java.util.Arrays;

public class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int index = -1;

        // Step 1: Find the breakpoint from the back [3, 4]
        // The breakpoint is the first index i where nums[i] < nums[i+1]
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                index = i;
                break;
            }
        }

        // Step 2: If no breakpoint exists, the array is in descending order [4, 5]
        // This is the largest permutation, so wrap around by reversing the whole array
        if (index == -1) {
            reverse(nums, 0, n - 1);
            return;
        }

        // Step 3: Find the smallest element greater than nums[index] to its right [1, 5, 6]
        for (int i = n - 1; i > index; i--) {
            if (nums[i] > nums[index]) {
                // Step 4: Swap the breakpoint element with this element [1, 6]
                swap(nums, i, index);
                break;
            }
        }

        // Step 5: Reverse the elements to the right of the breakpoint [1, 7]
        // This makes the suffix as small as possible (ascending order)
        reverse(nums, index + 1, n - 1);
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            swap(nums, start++, end--);
        }
    }
}