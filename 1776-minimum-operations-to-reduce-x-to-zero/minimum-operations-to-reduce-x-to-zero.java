class Solution {
    public int minOperations(int[] nums, int x) {
        int total=0;
        for(int num:nums){
            total+=num;
        }
        if(total<x){
            return -1;
        }
        int target=total-x;
        if(target==0)return nums.length;
        int n=nums.length;
        int left=0;
        int sum=0;
        int maxLen=-1;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            while(sum>target && left<=i){
                sum-=nums[left];
                left++;
            }
            if(sum==target){
                maxLen=Math.max(maxLen,i-left+1);
            }
        }
        return maxLen== -1? -1:n-maxLen;
    }
}