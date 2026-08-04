class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int max=0;
        for(int n:nums){
            max=Math.max(max,n);
        }
        int low=1;
        int ans=-1;
        int high=max;
        while(low<=high){
            int mid=(low+high)/2;
            if(sum(nums,mid)<=threshold){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }

    public int sum(int []arr,int div){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=(int)Math.ceil((double)arr[i]/(double)div);
        }
        return sum;
    }
}