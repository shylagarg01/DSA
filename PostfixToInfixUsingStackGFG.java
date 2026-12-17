class Solution {
    static String postToInfix(String s) {
        // code here
        Stack<String> st = new Stack<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                st.push(String.valueOf(ch));
            } else{
                String b = st.pop();
                String a = st.pop();
                String ans = "(" + a + ch + b + ")";
                st.push(ans);
            }
        }
        return st.pop();
    }
}
