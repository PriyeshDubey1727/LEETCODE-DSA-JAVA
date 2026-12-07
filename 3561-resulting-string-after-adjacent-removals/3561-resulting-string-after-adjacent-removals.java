class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Deque<Character> st = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i<n;i++){
            char ch = s.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
            }
            else{
                char top = st.peek();
                int diff = Math.abs(ch-top);
                if(diff==1 || diff==25){
                    st.pop();
                }
                else{
                    st.push(ch);
                }
            }
        }
        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}