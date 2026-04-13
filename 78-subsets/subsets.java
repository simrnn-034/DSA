class Solution {
    public List<List<Integer>> subsets(int[] nums) {
    
            List<List<Integer>> ans=new ArrayList<>();
            List<Integer> sub=new ArrayList<>();
            Sub(ans,nums,0,sub);
            return ans;
        

    }

    public void Sub(List<List<Integer>> ans, int []nums, int index,List<Integer> sub){
        if(nums.length==index){
            ans.add(new ArrayList<>(sub));
            return ;
        }
        Sub(ans,nums,index+1,sub);
        sub.add(nums[index]);
        Sub(ans,nums,index+1,sub);
        sub.remove(sub.size()-1);
    }
 
}