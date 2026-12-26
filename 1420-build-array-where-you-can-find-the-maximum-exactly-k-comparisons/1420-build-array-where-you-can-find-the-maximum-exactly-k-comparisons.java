class Solution {
    final int mod=1000000007;
    private long solve(int n,int m,int k,int i,int cost,int max,Long[][][] dp){
        if(i==n){
            if(cost==k){
                return 1;
            }
            return 0;
        }
        if(dp[i][cost][max]!=null){
            return dp[i][cost][max];
        }
        long res=0;
        for(int j=1;j<=m;j++){
            int a=cost;
            int b=max;
            if(j>max){
                b=j;
                a++;
            }
            res=(res+solve(n,m,k,i+1,a,b,dp))%mod;
        }
        return dp[i][cost][max]=res%mod;
    }
    public int numOfArrays(int n, int m, int k) {
        Long dp[][][]=new Long[51][101][101];
        return (int)solve(n,m,k,0,0,0,dp);
    }
}