class Solution {
public:
    int singleNumber(vector<int>& nums) {
        int result=0;
        for(int temp:nums){  
        result^=temp;

        } 
        return result;
    }
};