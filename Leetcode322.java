class Solution {
    public int coinChange(int[] coins, int amount) {
        // coins = [1,2,5]
        // amount = 11
        // 2 coin of 5 + 1 coin of 1 --> 11
        int[] dp = new int[amount+1];
        Arrays.fill(dp, amount+1);
        dp[0] = 0;
        for(int i=1; i<=amount; i++){
            for(int coin: coins){
                if(coin<=i){
                    dp[i] = Math.min(dp[i], 1+dp[i-coin]);
                }
            }
        }
        if(dp[amount]==amount+1){
            return -1;
        }
        return dp[amount];
    }
}
