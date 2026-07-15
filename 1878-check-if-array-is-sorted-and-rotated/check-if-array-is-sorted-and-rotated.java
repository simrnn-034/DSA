class Solution {
    public boolean check(int[] nums) {
        int k=-1;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]>nums[i+1]){
                k=i+1;
                break;
            }
        }
         if (k == -1)
            return true;
        for(int i=0;i<k-1;i++){
            if(nums[i]>nums[i+1]){
               return false;
            }
        }
        for(int i=k;i<nums.length-1;i++){
            if(nums[i]>nums[i+1]){
                return false;
            }
        }
        if(k != -1 && nums[nums.length-1] > nums[0])
    return false;
        return true;
    }
}