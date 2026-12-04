class Solution {
    public int firstMatchingIndex(String s) {
        int st=0, e=s.length()-1;
        while(st<=e){
            if(s.charAt(st)==s.charAt(e))return st;
            st++;
            e--;
        }
        return -1;
    }
}