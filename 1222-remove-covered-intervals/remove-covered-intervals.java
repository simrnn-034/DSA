// class Solution {
//     public int removeCoveredIntervals(int[][] intervals) {
//         int count=intervals.length;
//     int i=0;
//     int j=0;
//     while(i<intervals.length-1){
//         while(j<2){
            
//                 if(intervals[i][0]>=intervals[i+1][0] && intervals[i][j+1]<=intervals[i+1][j+1]){
//                         count--;
//                 }
//                 i++;
//                 j++;
         

//         }
//     }
//         return count;
//     }
// }

class Solution {
    public int removeCoveredIntervals(int[][] intervals) {
        int count = intervals.length;

        for (int i = 0; i < intervals.length; i++) {
            for (int j = 0; j < intervals.length; j++) {

                if (i == j) continue;

                if (intervals[j][0] <= intervals[i][0] &&
                    intervals[j][1] >= intervals[i][1]) {

                    count--;
                    break;
                }
            }
        }

        return count;
    }
}