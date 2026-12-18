// class Solution {
//     public int minimumTotal(List<List<Integer>> triangle) {
//         int sum = 0;
//         int row = 0;
//         int col = 0;
//         int ans = minSum(row, col, triangle, sum);
//         return ans;
//     }
//     public static int minSum(int row, int col, List<List<Integer>> triangle, int sum){
//         //Base case
//         if(row==triangle.size()-1){
//             return triangle.get(row).get(col);
//         }

//         int down = minSum(row+1, col, triangle, sum);
//         int diag = minSum(row+1, col+1, triangle, sum);

//         return triangle.get(row).get(col)+Math.min(down, diag);

//     }
// }

class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n];

        // Copy the bottom row as the base state
        List<Integer> lastRow = triangle.get(n - 1);
        for (int i = 0; i < n; i++) {
            dp[i] = lastRow.get(i);
        }

        // Fold upward from second-to-last row to row 0
        for (int row = n - 2; row >= 0; row--) {
            List<Integer> currRow = triangle.get(row);
            for (int col = 0; col <= row; col++) {
                dp[col] = currRow.get(col) + Math.min(dp[col], dp[col + 1]);
            }
        }

        return dp[0];
    }
}