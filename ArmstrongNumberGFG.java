class Solution {
    public boolean armstrongNumber(int n) {
        // code here
        int original = n;
        int sum = 0;
        int count = 0;
        while(n>0){
            count++;
            n/=10;
        }
        n=original;
        while(n>0){
            int last = n%10;
            sum+=Math.pow(last,count);
            n/=10;
        }
        if(sum==original){
            return true;
        } 
        return false;
    }
}
