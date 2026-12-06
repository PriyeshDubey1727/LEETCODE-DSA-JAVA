class Solution {
    public int[] simulateArray(int[] nums, int k) {
        while (k > 0) {
            int n = nums.length;
            int[] updated = nums.clone();
            for (int i = 0; i < n; i++) {
                if (i > 0 && nums[i] > nums[i - 1]) {
                    updated[i] = updated[i] + 1;
                }
                if (i < n - 1 && nums[i] <= nums[i + 1]) {
                    updated[i] = updated[i] - 1;
                }
            }
            nums = updated;
            k--;
        }
        return nums;
    }
}