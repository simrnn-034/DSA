class Solution {
    public long gcdSum(int[] nums) {
        int l=0;
        int r=0;
        int []ans=new int[nums.length];
        int max=0;
        while(r<nums.length){
            max=Math.max(max,nums[r]);
            ans[r]=gcd(nums[r],max);
            r++;
        }
        Arrays.sort(ans);
        long sum=0;
         int n = ans.length;
        for (int i = 0; i < n / 2; i++) {
            sum += gcd(ans[i], ans[n - 1 - i]);
        }
        return sum;
    }
    public int gcd(int a,int b){
        if(b==0){
            return a;
        }
        return gcd(b,a%b);
    }
}