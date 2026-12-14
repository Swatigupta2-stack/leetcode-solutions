class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        int res =0;
        for(int i =0; i<tokens.length; i++){
            String ch = tokens[i];
            
           if(ch.equals("+")){
           int a = st.pop();
           int b = st.pop();
           st.push(a+b);
           }
            else if(ch.equals("*")){
           int a = st.pop();
           int b = st.pop();
           st.push(a*b);
            }
            else if(ch.equals("-")){
           int b = st.pop();
           int a = st.pop();
           st.push(a-b);
            }
            else if(ch.equals("/")){
           int b = st.pop();
           int a = st.pop();
           st.push(a/b);
            }
            else {
                st.push(Integer.parseInt(ch));
            }
            
        }
        return st.pop();
    }
}