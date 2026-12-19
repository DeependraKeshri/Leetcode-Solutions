class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j=0;
        for(int i=0; i<words.length && j<s.length(); i++){
            String str=words[i];
            int k=0;
            while(k<str.length()){
                if(j==s.length() || str.charAt(k)!=s.charAt(j))return false;
                k++;
                j++;
            }
        }
        if(j!=s.length())return false;
        return true;
    }
}