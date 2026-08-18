class Solution {
    public int minimumCost(int[] cost) {
        Arrays.sort(cost);
        int count=0;
        int amount=0;
        for(int i=cost.length-1;i>=0;i--){
            count++;
            if(count==3){
                count=0;
                continue;
            }
            amount+=cost[i];
        }
        return amount;
    }
}