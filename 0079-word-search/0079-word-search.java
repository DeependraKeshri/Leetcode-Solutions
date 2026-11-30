class Solution {
    public boolean exist(char[][] board, String word) {
        int m=board.length, n=board[0].length;
        boolean arr[][]=new boolean[m][n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(word.charAt(0)==board[i][j] && exist(board, word, i, j,0, arr))return true;
            }
        }
        return false;
    }
    public boolean exist(char[][] board, String word, int r, int c, int i, boolean arr[][]){
        if(r<0 || r>=board.length || c<0 || c>=board[0].length)return false;
        if(arr[r][c] || board[r][c]!=word.charAt(i))return false;
        if(!arr[r][c] && i==word.length()-1){
            if(board[r][c]==word.charAt(i))return true;
            return false;
        }
        arr[r][c]=true;
        boolean ans1=exist(board, word, r+1, c, i+1, arr);
        boolean ans2=exist(board, word, r-1, c, i+1, arr);
        boolean ans3=exist(board, word, r, c+1, i+1, arr);
        boolean ans4=exist(board, word, r, c-1, i+1, arr);
        arr[r][c]=false;
        return ans1 || ans2 || ans3 || ans4;
    }
}