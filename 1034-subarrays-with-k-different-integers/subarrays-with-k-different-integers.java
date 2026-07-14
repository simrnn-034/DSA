class Solution {
    public int atMostK(int[] nums, int k) {
        int l=0;
        int r=0;
        int count=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        while(r<nums.length){
            map.put(nums[r],map.getOrDefault(nums[r],0)+1);
            
            while(map.size()>k){
                map.put(nums[l],map.get(nums[l])-1);
                if(map.get(nums[l])==0){
                    map.remove(nums[l]);
                   
                }
                 l++;
            }
            r++;
        count=count+(r-l+1);
        }
        return count;

    }
     public int subarraysWithKDistinct(int[] nums, int k) {

        // Exactly K = AtMost(K) - AtMost(K-1)
        return atMostK(nums, k) - atMostK(nums, k - 1);
    }
}