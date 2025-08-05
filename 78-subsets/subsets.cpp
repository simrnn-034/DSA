class Solution {
public:
void generateSet(int index,vector<int>&nums, vector<int>& current,vector<vector<int>>& result){
    if(index==nums.size()){
        result.push_back(current);
        return;
    }
    current.push_back(nums[index]);
    generateSet(index+1,nums,current,result);

    current.pop_back();
    generateSet(index+1,nums,current,result);

}
    vector<vector<int>> subsets(vector<int>& nums) {
        vector<int> current;
        vector<vector<int>> result;
        generateSet(0,nums,current,result);
        return result;
    }
};