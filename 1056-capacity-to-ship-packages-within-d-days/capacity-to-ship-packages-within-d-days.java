class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int max=0;
        int ans=0;
        int sum=0;
        for(int weight:weights){
            max=Math.max(max,weight);
            sum+=weight;
        }
        int low=max;
        int high=sum;
        while(low<=high){
            int mid=(low+high)/2;
            if(helper(weights,mid)<=days){
                    ans=mid;
                    high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;

    }
    public static int helper(int[]weights,int cap){
             int days=1;
             int load=0;
             for(int weight:weights){
                if(load+weight<=cap){
                    load+=weight;
                }
                else{
                    days++;
                    load=weight;
                }
             }
             return days;
    }
    
}