class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        Arrays.sort(nums);
        // List<Integer> ans=new ArrayList<>();
        int minV=nums[0];
        int maxV=nums[nums.length-1];
       
        for(int i=minV;i<=maxV;i++){
           boolean found=false;
           for(int num:nums){
            if(num==i){
                found=true;
                break;
            }
           }
           if(!found){
            ans.add(i);
           }
           }
        
return ans;
    }
}