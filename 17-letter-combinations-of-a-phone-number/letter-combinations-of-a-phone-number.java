class Solution {
    public List<String> letterCombinations(String digits) {
        if(digits.isEmpty()){
            ArrayList<String> list=new ArrayList<>();
            return list;
        }
        return phonePad("",digits);
    }

    public List<String> phonePad(String p,String up){
        if(up.isEmpty()){
            ArrayList<String> list =new ArrayList<>();
            list.add(p);
            return list;
        }
        Map<Character,String> map=new HashMap<>();
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");
        char digit=up.charAt(0);
        String letters=map.get(digit);
        ArrayList<String> ans=new ArrayList<>();
        for(int i=0;i<letters.length();i++){
            ans.addAll(phonePad(p+letters.charAt(i),up.substring(1)));
        }
        return ans;
        
    }
}