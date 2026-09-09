class Solution {
    public boolean check(int[] nums) {
        int k=-1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]<nums[i-1]){
                k=i;
                break;
            }
        }
        if(k==-1){
            return true;
        }
        for(int i=1;i<k;i++){
            if(nums[i-1]>nums[i]){
                return false;
            }
        }
        for(int i=k+1;i<nums.length;i++){
            if(nums[i-1]>nums[i]){
                return false;
            }
        }
        if(k!=-1 && nums[nums.length-1]>nums[0]){
            return false;
        }
        return true;
    }
}