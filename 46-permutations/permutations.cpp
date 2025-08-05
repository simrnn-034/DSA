class Solution {
public:
    void permuteHelper(vector<int>& nums, int index, vector<vector<int>>& result) {
        if (index == nums.size()) {
            result.push_back(nums); // Add the current permutation
            return;
        }

        for (int i = index; i < nums.size(); i++) {
            swap(nums[i], nums[index]); // Fix one element
            permuteHelper(nums, index + 1, result); // Recurse
            swap(nums[i], nums[index]); // Backtrack
        }
    }

    vector<vector<int>> permute(vector<int>& nums) {
        vector<vector<int>> result;
        permuteHelper(nums, 0, result); // Start from index 0
        return result;
    }
};
