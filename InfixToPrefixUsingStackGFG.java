class Solution {
    static int priority(char ch){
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
    static String infixToPrefix(String s) {
        // code here
        StringBuilder sb = new StringBuilder(s);
        sb = sb.reverse();
        for(int i=0; i<sb.length(); i++){
            if(sb.charAt(i) == '('){
                sb.setCharAt(i, ')');
            }
            else if(sb.charAt(i) == ')'){
                sb.setCharAt(i, '(');
            }
        }
        String str = sb.toString();
        Stack<Character> st = new Stack<>();
        String result = "";
        for(int i=0; i<s.length(); i++){
            char ch = str.charAt(i);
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
                while(!st.isEmpty() && st.peek()!='(' &&
                               (priority(ch)<priority(st.peek()) ||
                               (priority(ch)==priority(st.peek()) && ch=='^'))){
                    result+=st.pop();
                }
                st.push(ch);
            }
        }
        while(!st.isEmpty()){
            result+=st.pop();
        }
        StringBuilder revS = new StringBuilder(result);
        return revS.reverse().toString();
    }
}
