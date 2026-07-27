class Solution {
    public int findPeakElement(int[] nums) {
        // Arrays.sort();
        int max=Integer.MIN_VALUE;
        int idx=0;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
            if(nums[i]==max){
                idx=i;
            }
        }
        return idx;
    }
}