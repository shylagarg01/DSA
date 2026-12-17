class Solution {
    public static int pri(char ch){
        if(ch=='^'){
            return 3;
        }
        if(ch=='*' || ch=='/'){
            return 2;
        }
        if(ch=='+' || ch=='-'){
            return 1;
        }
        return -1;
    }
    public static String infixToPostfix(String s) {
        // code here
        Stack<Character> st = new Stack<>();
        String result = "";
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                result+=ch;
            }
            else if(ch=='('){
                st.push(ch);
            }
            else if(ch==')'){
                while(!st.isEmpty() && st.peek()!='('){
                    result+=st.pop();
                }
                st.pop();
            }
            else{
                while(!st.isEmpty() && ( (pri(ch)<pri(st.peek())) || ( ch!='^' && pri(ch) == pri(st.peek())))){
                    result+=st.pop();
                }
                st.push(ch);
            }
        }
        while(!st.isEmpty()){
            result+=st.pop();
        }
        return result;
    }
}
