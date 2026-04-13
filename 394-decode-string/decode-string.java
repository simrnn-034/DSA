class Solution {
    public String decodeString(String s) {
       
        Stack<Integer> numst=new Stack<>();
        Stack <String> strst=new Stack<>();
        int num=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                num=num*10+(ch-'0');
            }
            else if(ch=='['){
                numst.push(num);
                strst.push("[");
                num=0;
            }
            else if(ch==']'){
                String temp="";
                while(!strst.peek().equals("[")){
                    temp=strst.pop()+temp;
                }
                strst.pop();
                String ans="";
                int repeated=numst.pop();
                for(int j=0;j<repeated;j++){
                    ans+=temp;
                }
                strst.push(ans);

            }
            else{
                strst.push(String.valueOf(ch));
            }
        }
        String result="";
        while(!strst.isEmpty()){
            result=strst.pop()+result;
        }
        return result;
    }
}