class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        int i = 0;
        int count = 0;
        return count(nums, count, target, sum, i);
    }

    public static boolean check(int[] nums, int target, int sum, int i) {
        if(i >= nums.length) {
            return sum == target;
        }
        return false;
    }

    public static int count(int[] nums, int count, int target, int sum, int i) {
        // Base Case
        if(i >= nums.length) {
            boolean ans = check(nums, target, sum, i);
            if(ans) {
                count++;
            }
            return count;
        }
        // Include
        count = count(nums, count, target, sum + nums[i], i + 1);
        // Exclude
        count = count(nums, count, target, sum - nums[i], i + 1);
        return count;
    }
}