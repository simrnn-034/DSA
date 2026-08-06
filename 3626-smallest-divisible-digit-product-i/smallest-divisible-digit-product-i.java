class Solution {
    public int smallestNumber(int n, int t) {
        for(int i=n;i<=100;i++){
            if(product(i)%t==0){
                return i;
            }
        }
        return n;
        
    }
    public int product(int n){
        int ans=1;
        int n1=n;
        while(n1>0){
                int digit=n1%10;
                ans*=digit;
                n1/=10;
        }
        return ans;
    }
}