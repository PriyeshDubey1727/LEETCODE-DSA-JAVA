// class Solution {
//     public int minimizeTheDifference(int[][] mat, int target) {
//         int sum = 0;
//         int row = 0;
//         int ans = solve(mat, target, sum, row);
//         return ans;
//     }
//     public static int solve(int[][] mat, int target, int sum, int row){
//         //Base Case
//         if(row>=mat.length){
//             return Math.abs(target-sum);
//         }

//         int mini = Integer.MAX_VALUE;
//         for(int c:mat[row]){
//             int ans = solve(mat,target,sum+c,row+1);
//             mini = Math.min(ans,mini); 
//         }
//         return mini;
//     }
// }

class Solution {
    public int minimizeTheDifference(int[][] mat, int target) {
        int m = mat.length;
        // Max possible sum is 70 * 70 = 4900
        Integer[][] dp = new Integer[m][4901];
        return solve(mat, target, 0, 0, dp);
    }

    public static int solve(int[][] mat, int target, int sum, int row, Integer[][] dp) {
        if (row >= mat.length) {
            return Math.abs(target - sum);
        }
        if (dp[row][sum] != null) {
            return dp[row][sum];
        }
        int mini = Integer.MAX_VALUE;
        for (int c : mat[row]) {
            int ans = solve(mat, target, sum + c, row + 1, dp);
            mini = Math.min(ans, mini);
            // Early exit if we already found an exact match
            if (mini == 0) break;
        }
        return dp[row][sum] = mini;
    }
}