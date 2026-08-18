class Solution {
    public void moveZeroes(int[] nums) {
        int indx=0;
        for(int i=0;i<nums.length;i++){
                if(nums[i]!=0){
                    nums[indx++]=nums[i];
                }
        }
        while(indx<nums.length){
            nums[indx++]=0;
        }
    }
}