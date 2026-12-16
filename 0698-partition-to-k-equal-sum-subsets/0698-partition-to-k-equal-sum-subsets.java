// class Solution {
//     public boolean canPartitionKSubsets(int[] nums, int k) {
//         int n = nums.length;
//         int totalSum = 0;
//         for(int i = 0; i < n; i++){
//             totalSum += nums[i];
//         }
//         if(totalSum % k != 0){
//             return false;
//         }
//         if(n < k){
//             return false;
//         }
//         int target = totalSum / k;
//         boolean[] visited = new boolean[n];
//         return check(nums, visited, target, 0, 0, k);
//     }

//     public static boolean check(int[] nums, boolean[] visited,int target, int currentSum,int i, int k){
//         // Base case
//         if(k == 1){
//             return true;
//         }
//         // Current subset completed
//         if(currentSum == target){
//             return check(nums, visited, target, 0, 0, k - 1);
//         }
//         if(i >= nums.length){
//             return false;
//         }

//         // Include
//         boolean inc = false;
//         if(visited[i] == false && currentSum + nums[i] <= target){
//             visited[i] = true;
//             inc = check(nums, visited, target,currentSum + nums[i], i + 1, k);
//             if(inc){
//                 return true;
//             }
//             visited[i] = false;
//         }

//         // Exclude
//         boolean exc = check(nums, visited, target,currentSum, i + 1, k);

//         return inc || exc;
//     }
// }



import java.util.Arrays;
class Solution {
    int[] dp;
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int n = nums.length;
        int totalSum = 0;
        for(int i = 0; i < n; i++){
            totalSum += nums[i];
        }
        if(totalSum % k != 0 || n < k){
            return false;
        }
        int target = totalSum / k;
        Arrays.sort(nums);
        // Descending order
        for(int i = 0; i < n / 2; i++){
            int temp = nums[i];
            nums[i] = nums[n - 1 - i];
            nums[n - 1 - i] = temp;
        }
        if(nums[0] > target){
            return false;
        }
        dp = new int[1 << n];
        return check(nums, target, 0, 0, k);
    }

    public boolean check(int[] nums, int target,int mask, int currentSum, int k){
        // All subsets completed
        if(mask == (1 << nums.length) - 1){
            return true;
        }
        // Memoizatio
        if(dp[mask] != 0){
            return dp[mask] == 1;
        }

        // Current subset completed
        if(currentSum == target){
            boolean ans = check(nums, target, mask, 0, k - 1);
            dp[mask] = ans ? 1 : -1;
            return ans;
        }
        // Only one subset remains
        if(k == 1){
            return true;
        }
        // Include
        boolean inc = false;
        for(int i = 0; i < nums.length; i++){
            if((mask & (1 << i)) == 0 &&
               currentSum + nums[i] <= target){
                inc = check(nums, target,mask | (1 << i),currentSum + nums[i], k);
                if(inc){
                    dp[mask] = 1;
                    return true;
                }
            }
            // Exclude is represented by trying the next unused element.
        }
        dp[mask] = -1;
        return false;
    }
}
