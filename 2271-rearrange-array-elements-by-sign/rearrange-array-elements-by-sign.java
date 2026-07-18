class Solution {
    public int[] rearrangeArray(int[] nums) {

        int idx_pos = 0;
        int idx_neg = 0;

        int[] pos = new int[nums.length / 2];
        int[] neg = new int[nums.length / 2];

        for (int num : nums) {
            if (num > 0) {
                pos[idx_pos++] = num;
            } else {
                neg[idx_neg++] = num;
            }
        }

        int posi = 0;
        int negi = 0;

        int[] ans = new int[nums.length];

        for (int i = 0; i < nums.length; i += 2) {
            ans[i] = pos[posi++];
            ans[i + 1] = neg[negi++];
        }

        return ans;
    }
}