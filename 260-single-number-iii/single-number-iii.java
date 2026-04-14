class Solution {
    public int[] singleNumber(int[] nums) {
        int xor=0;
        
        for(int i=0;i<nums.length;i++){
            xor^=nums[i];
        }
        int rightmost=xor &(-xor);
        int y=0;
        int x=0;
        for(int i=0;i<nums.length;i++){
            if((nums[i] & rightmost)!=0){
                x^=nums[i];
            }
            else{
                y^=nums[i];
            }
        }
        return new int[]{x,y};
    }
}