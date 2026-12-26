class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> lst = new ArrayList<>();
        int[] s = new int[101];
        for(int b : bulbs){
            if(s[b]==0){
                s[b]=1;
            }
            else{
                s[b]=0;
            }
        }
        for(int i = 1;i<=100;i++){
            if(s[i]==1){
                lst.add(i);
            }
        }
        return lst;
    }
}