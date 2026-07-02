class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet <Integer> set=new HashSet<>();
        for(int num: nums){
            set.add(num);
        }
        int large=0;
        for(int i:set){
            if(!set.contains(i-1)){
                int curr=i;
                int length=1;
            while(set.contains(curr+1)){
                    curr++;
                    length++;
                }
                large=Math.max(large,length);
            }
        }
        return large;
    }
}