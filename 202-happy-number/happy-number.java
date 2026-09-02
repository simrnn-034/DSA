class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set=new HashSet<>();
        boolean flag=false;
        while(set.add(n)){
            n=sum(n);
            if(n==1){
                flag=true;
                return true;
            }

        }
        return false;
    }
        
    
    public int sum(int n){
        int ans=0;
        while(n!=0){
            int dig=n%10;
            ans+=(int)Math.pow(dig,2);
            n/=10;
        }
        return ans;
    }

}