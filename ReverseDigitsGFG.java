class Solution {
    public int reverseDigits(int n) {
        // Code here
        int original = n;
        int rev = 0;
        while(n>0){
            int last = n%10;
            rev = rev*10 + last;
            n/=10;
        }
        return rev;
    }
}
