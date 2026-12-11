class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        for(int i = 0;i<n;i++){
            dp[i] = -1;
        }

        return getMaxMoney(nums,n,0,dp);
    }
    public static int getMaxMoney(int[] nums, int n, int i, int[] dp){
        //base case
        if(i>=n){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        int money = nums[i];
        int skip2 = money +  getMaxMoney(nums,n,i+2, dp);
        int skip1 = getMaxMoney(nums,n,i+1, dp);

        dp[i] = Math.max(skip1,skip2);
        return dp[i];

    }
}