class Solution {
    public int firstMissingPositive(int[] nums) {
        int max=1;
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums){
            if(!set.contains(num)){
                set.add(num);
            }
            if(num<0){
                continue;
            }
                max=Math.max(num,max);
        }
        for(int i=1;i<=max;i++){
            if(!set.contains(i)){
                return i;
            }
            
        }
        return max+1;
    }
}