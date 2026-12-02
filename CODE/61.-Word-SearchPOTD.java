class Solution {
    public boolean exist(char[][] board, String word) {
        int m=board.length;
        int n=board[0].length;
        char fc=word.charAt(0);
        boolean found=false;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]==fc){
                    found=(found||rec(0,i,j,board,word));
                }
            }
        }
        return found;
    }
    static boolean rec(int ind,int i,int j,char[][] arr,String str){
        if(ind==str.length()){
            return true;
        }
        if(i<0 || i>=arr.length || j<0 || j>=arr[0].length || arr[i][j]!=str.charAt(ind)){
            return false;
        }
        char dum=arr[i][j];
        arr[i][j]='#';
        boolean l=rec(ind+1,i,j-1,arr,str);
        boolean r=rec(ind+1,i,j+1,arr,str);
        boolean t=rec(ind+1,i-1,j,arr,str);
        boolean d=rec(ind+1,i+1,j,arr,str);
        arr[i][j]=dum;
        return (l||r||t||d);
    }
}