class Solution {
    public int numIslands(char[][] grid) {
       int m=grid.length;
       int n=grid[0].length;
       int cnt=0;
       for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1'){
                    dfs(grid,i,j);
                    cnt++;
                }
            }
       }
       return cnt;
    }
    static void dfs(char[][] arr,int i,int j){
        if(i<0 || j<0 || i>=arr.length || j>=arr[0].length || arr[i][j]=='0'){
            return;
        }
        arr[i][j]='0';
        dfs(arr,i+1,j);
        dfs(arr,i,j+1);
        dfs(arr,i+1,j+1);
        dfs(arr,i-1,j);
        dfs(arr,i,j-1);
        dfs(arr,i-1,j-1);
        dfs(arr,i+1,j-1);
        dfs(arr,i-1,j+1);
        return;
    }
}

