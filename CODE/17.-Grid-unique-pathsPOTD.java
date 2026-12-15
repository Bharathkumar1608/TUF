class Solution {
    public int uniquePaths(int m, int n) {
        int[][] arr=new int[m][n];
        return rec(arr,0,0);
    }
    static int rec(int[][] arr,int i,int j){
        if(i>=arr.length || j>=arr[0].length){
            return 0;
        }
        if(i==arr.length-1 || j==arr[0].length){
            return 1;
        }
        // int d=rec(arr,i+1,j);
        // int r=rec(arr,i,j+1);
        return (rec(arr,i+1,j)+rec(arr,i,j+1));
    }
}