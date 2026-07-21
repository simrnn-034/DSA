class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            int currans=1;
            List<Integer> row=new ArrayList<>();
            for(int j=0;j<=i;j++){
                    row.add(currans);
                currans=currans*(i-j)/(j+1);
            
            }
            ans.add(row);
       
        }
        return ans;
    }
}