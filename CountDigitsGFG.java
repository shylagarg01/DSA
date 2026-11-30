class Solution {
    public int countDigits(int n) {
        // Code here
        int count = 0;
        while(n>0){
            count++;
            n/=10;
        }
        if(count==0){
            return 1;
        }
        return count;
    }
}
