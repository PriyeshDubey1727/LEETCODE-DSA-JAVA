class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> lst = new ArrayList<>();
        List<Integer> st = new ArrayList<>();
        int i = 0;
        allSubsets(nums,i,st,lst);
        return lst;
    }
    public static void allSubsets(int[] nums, int i, List<Integer> st, List<List<Integer>> lst){
        //Base Case
        if(i>=nums.length){
            lst.add(new ArrayList<>(st));
            return;
        }

        //Processing work 
        int a = nums[i];

        //include 
        st.add(a);
        allSubsets(nums,i+1,st,lst);

        //exclude
        st.remove(st.size()-1);
        allSubsets(nums,i+1,st,lst);

    }
}