//Iterative Solution 
class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        int mR = 0;
        for(int i = 0;i<n;i++){
            if(i>mR){
                return false;
            }
            mR = Math.max(mR, i+nums[i]);
            if(mR>=n-1){
                return true;
            }
        }
        return true;
    }
}