class Solution {
    public int coinChange(int[] coins, int amount) {
        //dp[i] = # fewest number of coins to make up exact target amount i
        //dp[i] = min(dp[i-c]) + 1 for every c
        //dp[0] = 0
        int[] dp = new int[amount+1];
        Arrays.fill(dp, amount+3);
        dp[0] = 0;
        for(int i = 1; i <= amount; i++){
            for(int coin: coins){
                if(i - coin >= 0){
                    dp[i] = Math.min(dp[i], dp[i-coin] + 1);
                }
            }
        }
        return dp[amount] == amount+3 ? -1 : dp[amount];
    }
}
