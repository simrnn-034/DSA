class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int bestprofit=0;
        int minprice=prices[0];
        for(int i=1;i<n;i++){
            minprice=Math.min(minprice,prices[i]);
            int currprofit=prices[i]-minprice;
            bestprofit=Math.max(currprofit,bestprofit);
        }
        return bestprofit;
    }
}