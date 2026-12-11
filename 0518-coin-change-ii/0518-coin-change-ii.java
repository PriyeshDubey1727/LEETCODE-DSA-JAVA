// RECURSIVE APPROACH
// class Solution {
//     public int change(int amount, int[] coins) {
//         int n = coins.length;
//         return nOC(amount,coins,0,n);
//     }
//     public static int nOC(int amount, int[] coins, int i,int n){
//         //Base Case
//         if(amount==0){
//             return 1;
//         }
//         if(amount<0 || i>=n){
//             return 0;
//         }
//         //include 
//         int inc = nOC(amount-coins[i],coins,i,n);
//         //exclude
//         int exc = nOC(amount,coins,i+1,n);
        
//         //sum just because it asks for the total no of ways
//         return exc+inc;
//     }
// }

class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        long[][] dp = new long[n][amount + 1];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= amount; j++) {
                dp[i][j] = -1;
            }
        }
        return (int) nOC(amount, coins, 0, n, dp);
    }

    public static long nOC(int amount, int[] coins, int i, int n, long[][] dp) {
        // Base Case
        if (amount == 0) {
            return 1;
        }
        if (amount < 0 || i >= n) {
            return 0;
        }
        // Memoization
        if (dp[i][amount] != -1) {
            return dp[i][amount];
        }
        // Include
        long inc = nOC(amount - coins[i], coins, i, n, dp);
        // Exclude
        long exc = nOC(amount, coins, i + 1, n, dp);
        return dp[i][amount] = inc + exc;
    }
}