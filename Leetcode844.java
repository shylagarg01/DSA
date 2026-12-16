class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> st1 = new Stack<>();
        Stack<Character> st2 = new Stack<>();
        for(char c:s.toCharArray()){
            if(c=='#'){
                if(st1.isEmpty()){
                    continue;
                }
                st1.pop();
            } else{
                st1.push(c);
            }
        }
        String result1 = "";
        for(char c:st1){
            result1+=c;
        }
        for(char c:t.toCharArray()){
            if(c=='#'){
                if(st2.isEmpty()){
                    continue;
                }
                st2.pop();
            } else{
                st2.push(c);
            }
        }
        String result2 = "";
        for(char c:st2){
            result2+=c;
        }
        return result1.equals(result2);
    }
}
