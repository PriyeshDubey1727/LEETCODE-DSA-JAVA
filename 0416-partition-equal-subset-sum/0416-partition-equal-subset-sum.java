// class Solution {
//     public boolean canPartition(int[] nums) {
//         int n = nums.length;
//         int totalSum = 0;
//         for(int i = 0;i<n;i++){
//             totalSum+=nums[i];
//         }
//         if(totalSum%2!=0){
//             return false;
//         }
//         int target = totalSum/2;
//         boolean ans = check(nums,target,0);
//         return ans;
//     }
//     public static boolean check(int[] nums, int target, int i){
//         //Base Case
//         if(target==0){
//             return true;
//         }
//         if(i>=nums.length){
//             return false;
//         }
//         if(target < 0){
//             return false;
//         }
//         //include
//         boolean inc = check(nums,target-nums[i],i+1);
//         //exclude
//         boolean exc = check(nums,target,i+1);

//         //final ans
//         return inc||exc;
//     }
// }


class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int totalSum = 0;
        for(int i = 0; i < n; i++){
            totalSum += nums[i];
        }
        if(totalSum % 2 != 0){
            return false;
        }
        int target = totalSum / 2;
        int[][] dp = new int[n][target + 1];
        for(int i = 0; i < n; i++){
            for(int j = 0; j <= target; j++){
                dp[i][j] = -1;
            }
        }
        return check(nums, target, 0, dp);
    }

    public static boolean check(int[] nums, int target, int i, int[][] dp){
        // Base Case
        if(target == 0){
            return true;
        }
        if(i >= nums.length || target < 0){
            return false;
        }
        // Already calculated
        if(dp[i][target] != -1){
            return dp[i][target] == 1;
        }
        // Include
        boolean inc = check(nums, target - nums[i], i + 1, dp);
        // Exclude
        boolean exc = check(nums, target, i + 1, dp);
        boolean ans = inc || exc;
        if(ans){
            dp[i][target] = 1;
        }
        else{
            dp[i][target] = 0;
        }
        return ans;
    }
}