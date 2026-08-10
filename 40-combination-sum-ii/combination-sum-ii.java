class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        Arrays.sort(candidates);
        helper(0,target,candidates,ans,ds);
        return ans;
    }
    public void helper(int idx,int target,int arr[],List<List<Integer>> ans,List<Integer> ds){
        if(idx==arr.length){
            if(target==0){
                ans.add(new ArrayList<>(ds));
            }
            return;
        }

        if(arr[idx]<=target){
            ds.add(arr[idx]);
            helper(idx+1,target-arr[idx],arr,ans,ds);
            ds.remove(ds.size()-1);

        }
         int next = idx + 1;

        while (next < arr.length && arr[next] == arr[idx]) {
            next++;
        }
        helper(next,target,arr,ans,ds);
    }
}