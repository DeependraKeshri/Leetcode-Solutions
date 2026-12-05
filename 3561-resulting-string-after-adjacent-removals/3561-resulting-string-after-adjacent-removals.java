class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        int i=0;
        while(i<s.length()){
            char ch=s.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
            }else{
                int val=Math.abs(ch-st.peek());
                if(val==1 || val==25){
                    st.pop();
                }else{
                    st.push(ch);
                }
            }
            i++;
        }
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}