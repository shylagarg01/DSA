class Solution {
    public boolean isBalanced(String s) {
        // code here
        Stack<Character> st = new Stack<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch=='(' || ch=='[' || ch=='{'){
                st.push(ch);
            } else{
                if(st.isEmpty()){
                    return false;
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
                return false;
            }
        }
        if(!st.isEmpty()){
            return false;
        }
        return true;
    }
}
