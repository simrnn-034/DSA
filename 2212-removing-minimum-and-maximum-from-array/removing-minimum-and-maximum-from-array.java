class Solution {
    public int minimumDeletions(int[] nums) {
        // if(nums.length==1){
        //     return 1;
        // }
        int n=nums.length;
        int max=Integer.MIN_VALUE;
        int max_idx=-1;
        int min_idx=-1;
        int min=Integer.MAX_VALUE;
       for(int i=0;i<nums.length;i++){
        if(nums[i]<min){
            min=nums[i];
            min_idx=i;
        }
        if(nums[i]>max){
            max=nums[i];
            max_idx=i;
        }
        
       }
       int left=Math.min(max_idx,min_idx);
       int right=Math.max(max_idx,min_idx);
       int fromleft=right+1;
       int fromright=n-left;
       int fromboth=(left+1)+(n-right);
       return Math.min(fromboth,Math.min(fromright,fromleft));
       
    }
}