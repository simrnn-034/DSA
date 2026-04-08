class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> s=new Stack<>();
        for(String ch:tokens){
             if(ch.equals("+") || ch.equals("-") || ch.equals("*") || ch.equals("/") || ch.equals("^")){
                int a=s.pop();
                int b=s.pop();
                if(ch.equals("+")){
                   s.push(a+b);
                }
                else if(ch.equals("-")){
                    s.push(b-a);
                }
                else if(ch.equals("*")){
                    s.push(a*b);
                }
                else if(ch.equals("/")){
                    s.push(b/a);
                }
             
            }
            else{
                s.push(Integer.parseInt(ch));
            }
           
        }
         return s.pop();
    }
}