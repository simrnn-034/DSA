class MinStack {
    ArrayList <Integer> main;
    ArrayList <Integer> minVals;
    public MinStack() {
        main=new ArrayList<>();
        minVals=new ArrayList<>();
    }
    
    public void push(int val) {
        if(main.size()==0){
            minVals.add(val);
        }
        else if(val<=minVals.get(minVals.size()-1)){
            minVals.add(val);
        }
        main.add(val);
    }
    
    public void pop() {
        if(main.size()==0){
            return;
        }
        int val=main.get(main.size()-1);
        if(val==minVals.get(minVals.size()-1)){
            minVals.remove(minVals.size()-1);
           
        }
        main.remove(main.size()-1);
    }
    
    public int top() {
        return main.get((main.size()-1));
    }
    
    public int getMin() {
        if(minVals.size()==0){
            return -1;
        }
        return minVals.get(minVals.size()-1);
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */