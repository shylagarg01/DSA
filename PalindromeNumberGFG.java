class Solution {
    public boolean isPalindrome(int n) {
        // code here
        if(n<0){
            n = -(n);
        }
        int original = n;
        int rev = 0;
        if(n==0){
            return true;
        }
        
        while(n>0){
            int lastDigit = n%10;
            rev = rev*10+lastDigit;
            n/=10;
        }
        if(rev==original){
            return true;
        } else{
            return false;
        }
    }
}
