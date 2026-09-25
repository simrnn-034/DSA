class Solution {
    public int[] finalPrices(int[] prices) {
        int ans[]=new int[prices.length];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<prices.length;i++){
            if(i==prices.length-1){
                ans[i]=prices[prices.length-1];
            }
           int curr=prices[i];
           for(int j=i+1;j<prices.length;j++){
            if(curr>=prices[j]){
                int discount=curr-prices[j];
                ans[i]=discount;
                break;
            }
            else{
                ans[i]=prices[i];
            }
           }
        }
        return ans;
    }
}