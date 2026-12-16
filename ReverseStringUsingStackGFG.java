class Solution {
    public String reverse(String s) {
        // code here
        String result = "";
        Stack<Character> st = new Stack<>();
        for(char c:s.toCharArray()){
            st.push(c);
        }
        while(!st.isEmpty()){
            result+=st.pop();
        }
        return result;
    }
}
