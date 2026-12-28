class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> lst = new ArrayList<>();
        List<Integer> st = new ArrayList<>();
        int i = 0;
        int target = n;
        int[] candidates = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int count = k;
        check(candidates, target, st, lst, i, count);
        return lst;
    }

    public static void check(int[] candidates, int target, List<Integer> st, List<List<Integer>> lst, int i, int count) {
        // Base Case
        if (count == 0 && target == 0) {
            lst.add(new ArrayList<>(st));
            return;
        }
        if (target < 0 || count < 0) {
            return;
        }
        if (i >= candidates.length) {
            return;
        }

        int s = candidates[i];
        // include
        st.add(s);
        check(candidates, target - s, st, lst, i + 1, count - 1);
        st.remove(st.size() - 1);

        // exclude
        while (i + 1 < candidates.length && candidates[i] == candidates[i + 1]) {
            i++;
        }
        check(candidates, target, st, lst, i + 1, count);
    }
}