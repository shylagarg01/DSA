class Solution {
    public int minParentheses(String s) {
        // code here
        Stack<Character> st = new Stack<>();
        int count = 0;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch=='(' || ch=='[' || ch=='{'){
                st.push(ch);
            }
            else{
                if(st.isEmpty()){
                    count++;
                    continue;
                }
                char b = st.pop();
                if(ch==')' && b=='('){
                    continue;
                }
                if(ch==']' && b=='['){
                    continue;
                }
                if(ch=='}' && b=='{'){
                    continue;
                }
                count++;
                
            }
        }
        if(!st.isEmpty()){
            count+=st.size();
        }
        return count;
    }
}
