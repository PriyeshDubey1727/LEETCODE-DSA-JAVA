class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> lst = new ArrayList<>();
        List<Integer> st = new ArrayList<>();
        int i = 0;
        check(candidates, target, st, lst, i);
        return lst;
    }
    public static void check(int[] candidates, int target, List<Integer> st, List<List<Integer>> lst, int i){
        //Base Case
        if(target==0){
            lst.add(new ArrayList<>(st));
            return;
        }
        if(target<0){
            return;
        }
        if(i>=candidates.length){
            return;
        }
        
        int s = candidates[i];
        //include 
        st.add(s);
        check(candidates, target-s, st, lst, i+1);
        st.remove(st.size()-1);
        //exclude
        while(i+1<candidates.length && candidates[i]==candidates[i+1]){
            i++;
        }
        check(candidates, target, st, lst, i+1);
    }
}