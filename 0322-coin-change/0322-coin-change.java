//RECURSIVE SOLUTION 
// class Solution {
//     public int coinChange(int[] coins, int amount) {
//         int n = coins.length;
//         int ans = nOC(amount, coins, 0, n);
//         if(ans == Integer.MAX_VALUE){
//             return -1;
//         }
//         return ans;
//     }

//     public static int nOC(int amount, int[] coins, int i, int n) {
//         // Base Case
//         if(amount == 0){
//             return 0;
//         }
//         if(amount < 0 || i >= n){
//             return Integer.MAX_VALUE;
//         }
//         // Include
//         int inc = Integer.MAX_VALUE;
//         int result = nOC(amount - coins[i], coins, i, n);
//         if(result != Integer.MAX_VALUE){
//             inc = 1 + result;
//         }
//         // Exclude
//         int exc = nOC(amount, coins, i + 1, n);
//         return Math.min(inc, exc);
//     }
// }


//OPTIMIZED SOLUTION USING
class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];
        for(int i = 0; i < n; i++){
            for(int j = 0; j <= amount; j++){
                dp[i][j] = -1;
            }
        }
        int ans = nOC(amount, coins, 0, n, dp);
        if(ans == Integer.MAX_VALUE){
            return -1;
        }
        return ans;
    }

    public static int nOC(int amount, int[] coins, int i, int n, int[][] dp) {
        // Base Case
        if(amount == 0){
            return 0;
        }
        if(amount < 0 || i >= n){
            return Integer.MAX_VALUE;
        }
        // Check DP
        if(dp[i][amount] != -1){
            return dp[i][amount];
        }
        // Include
        int inc = Integer.MAX_VALUE;
        int result = nOC(amount - coins[i], coins, i, n, dp);
        if(result != Integer.MAX_VALUE){
            inc = 1 + result;
        }
        // Exclude
        int exc = nOC(amount, coins, i + 1, n, dp);
        dp[i][amount] = Math.min(inc, exc);
        return dp[i][amount];
    }
}
