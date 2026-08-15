class Solution {
    public int removeDuplicates(int[] nums) {
        int indx=0;
        HashSet<Integer> set=new HashSet<>();
        for(int val:nums){
            if(!set.contains(val)){
            set.add(val);
            nums[indx++]=val;
            }
        }
        return set.size();
    }
}