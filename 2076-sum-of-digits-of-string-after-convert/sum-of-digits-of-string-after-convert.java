class Solution {
    public int getLucky(String s, int k) {
        int x=0;
        String ans="";
         for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            ans+=ch-'a'+1;

        }
      
            for(int i=0;i<ans.length();i++){
                x+=(ans.charAt(i)-'0');
            }
            k--;
            while(k>0){
                int sum=0;
                while(x>0){
                int dig=x%10;
                sum+=dig;
                x/=10;
                }
                x=sum;
                k--;

            }
            
        
    
     
     return x;  
    }
}