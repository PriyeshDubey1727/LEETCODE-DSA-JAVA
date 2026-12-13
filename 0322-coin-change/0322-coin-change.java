
class Solution {
    public int coinChange(int[] coins, int amount) {

        int n = coins.length;

        int[] dp = new int[amount + 1];

        for (int i = 0; i <= amount; i++) {
            dp[i] = amount + 1;
        }

        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {

            for (int j = 0; j < n; j++) {

                if (coins[j] <= i) {
                    dp[i] = Math.min(dp[i],
                            1 + dp[i - coins[j]]);
                }
            }
        }

        if (dp[amount] == amount + 1) {
            return -1;
        }

        return dp[amount];
    }
}
