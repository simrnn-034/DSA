class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
       Set<Integer> set=new HashSet<Integer>(k);
        int i=0,j=0;
        int n=nums.length;
        while(j<=k && j<n){
            if(!set.add(nums[j++])){
                return true;
            }
        }

        while(j<n){
            set.remove(nums[i++]);
            if(!set.add(nums[j++])){
                return true;
            }
        }
        return false;
    }
}