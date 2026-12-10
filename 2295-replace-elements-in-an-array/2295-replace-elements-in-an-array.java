// class Solution {
//     public int[] arrayChange(int[] nums, int[][] operations) {
//         //Brute Force
//         for(int i = 0;i<operations.length;i++){
//             int oldValue = operations[i][0];
//             int newValue = operations[i][1];
//             for(int j = 0;j<nums.length;j++){
//                 if(nums[j]==oldValue){
//                     nums[j] = newValue;
//                     break;
//                 }
//             }
//         }
//         return nums;
//     }
// }

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        // Step 1: Store value and index in HashMap
        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i],i);
        }
        // Step 2: Process operations
        for(int i = 0; i < operations.length; i++) {
            int oldValue = operations[i][0];
            int newValue = operations[i][1];
            // Find index of oldValue
            int index = map.get(oldValue);
            // Update array
            nums[index] = newValue;
            // Update HashMap
            map.remove(oldValue);
            map.put(newValue, index);
        }
        return nums;
    }
}