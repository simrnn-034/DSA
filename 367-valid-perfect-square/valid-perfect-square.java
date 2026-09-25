class Solution {
    public boolean isPerfectSquare(int num) {
        int left=1;
        int right=num;
        while(left<=right){
            int mid=left+(right-left)/2;
            int rem=num/mid;int remain=num%mid;
            if(rem==mid && remain==0)return true;
            if(rem>mid){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return false;
    }
}