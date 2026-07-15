class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return helper(nums,k)-helper(nums,k-1);
    }
    public int helper(int []nums,int k){
        if(k<0){
            return 0;
        }
        int l=0;
        int r=0;
        int count=0;
        int subcount=0;
        while(r<nums.length){
            if(nums[r]%2!=0){
                count++;
            }
            while(count>k){
                if(nums[l]%2!=0){
                    count--;
                }
                l++;
            }
            subcount+=(r-l+1);
            r++;
        }
        return subcount;
    }
}