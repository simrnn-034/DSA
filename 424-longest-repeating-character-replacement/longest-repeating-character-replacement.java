// class Solution {
//     public int characterReplacement(String s, int k) {
//     int l=0;
//     int r=0;
//     int max=0;
//     int maxLen=0;
//     int[]freq=new int[26];
//     while(r<s.length()){
//             char ch=s.charAt(r);
//             freq[ch-'A']++;
//             max=Math.max(max,freq[ch-'A']);
//             int changes=(r-l+1)-max;
//         if(changes<=k){
//             maxLen=Math.max(maxLen,(r-l+1));
//         }
//          if(changes>k){
//             char left=s.charAt(l);
//             freq[ch-'A']--;
//             l++;
//         }
//         r++;
//     } 
//     return maxLen;   
//     }
// }
class Solution {
    public int characterReplacement(String s, int k) {
     int l=0;
     int r=0;
     int max=0;
     int maxlen=0;
    int []hash=new int[26];
     while(r<s.length()){
        char ch=s.charAt(r);
       hash[ch-'A']++;
       max=Math.max(max,hash[ch-'A']);
        int changes=(r-l+1)-max;
        if(changes<=k){
                maxlen=Math.max(maxlen,(r-l+1));
        }
        if(changes>k){
            char left=s.charAt(l);
            hash[left-'A']--;
            l++;
        }
        r++;
     }  
     return maxlen; 
    }
}