class Solution {
    boolean palindrome(int i, String s){
        int n = s.length();
        if(i>=n/2){
            return true;
        }
        if(s.charAt(i)!= s.charAt(n-i-1)){
            return false;
        }
        
        return palindrome(i+1, s);
    }
    boolean isPalindrome(String s) {
        // code here
        if(palindrome(0,s)){
            return true;
        } else{
            return false;
        }
        
    }
}
