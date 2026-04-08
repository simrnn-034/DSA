class Solution {
    public List<List<Integer>> subsets(int[] nums) {
       List<List<Integer>> ans=new ArrayList<>();
        List<Integer>subset=new ArrayList<>();
        subseq(ans,nums,subset,0);
        return ans;
    }
    public void subseq(List<List<Integer>> ans,int[]nums,List<Integer> subset,int index){
        if(index==nums.length){
            ans.add(new ArrayList<>(subset));
            return;
        }
        subseq(ans,nums,subset,index+1);
        subset.add(nums[index]);
        subseq(ans,nums,subset,index+1);
        subset.remove(subset.size()-1);
       
    }
}