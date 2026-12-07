class Solution {
    public int lengthOfLIS(int[] nums) {
        // [10,9,2,5,3,7,101,18]
        // -> subsequence mein element need not be continuous but it must be in order

        // DP state --> 
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp,1);
        int maxLength = 1;
        for(int i=1; i<n; i++){
            for(int j=0; j<i; j++){
                if(nums[i]>nums[j]){
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxLength = Math.max(maxLength, dp[i]);
        }
        return maxLength;


    }
}
