class Solution {
    public int[][] rangeAddQueries(int n, int[][] queries) {
        int[][] a=new int[n+1][n+1];
        for(int q[]:queries){
            int x1=q[0];
            int y1=q[1];
            int x2=q[2];
            int y2=q[3];
            a[x1][y1]++;
            a[x2+1][y1]--;
            a[x2+1][y2+1]++;
            a[x1][y2+1]--;
        }
        int[][] res=new int[n][n];
        for(int i=0;i<n;i++){
            res[i][0]=a[i][0];
        }
        for(int i=0;i<n;i++){
            for(int j=1;j<n;j++){
                res[i][j]=res[i][j-1]+a[i][j];
            }
        }
        for(int i=0;i<n;i++){
            for(int j=1;j<n;j++){
                res[j][i]+=res[j-1][i];
            }
        }
        return res;
    }
}