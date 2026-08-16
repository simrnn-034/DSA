class Solution {
    public void moveZeroes(int[] nums) {
        int indx=0;
       for(int val:nums){
        if(val!=0){
        nums[indx++]=val;
        }
       }
       while(indx<nums.length){
        nums[indx++]=0;
       }
    }
}