class Solution {
    public int maxSubArray(int[] nums) {
        int n=nums.length;
        int currsum=0;
        int maxSum=nums[0];
        for(int i=0;i<n;i++){
            currsum+=nums[i];
            maxSum=Math.max(currsum,maxSum);
            if(currsum<0){
                currsum=0;
            }
        }
        return maxSum;
    }
}