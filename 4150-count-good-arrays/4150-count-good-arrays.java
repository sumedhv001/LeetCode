class Solution {
    final int mod=1000000007;

    public int countGoodArrays(int[] nums) {
        int max=100;
        int[] prev=new int[max+2];
        int[] curr=new int[max+2];

        for(int i=1;i<=nums[0];i++){
            prev[i]=1;
        }

        for(int i=1;i<nums.length;i++){
            Arrays.fill(curr,0);

            for(int j=1;j<=nums[i];j++){
                curr[j]=(int)(((long)prev[j-1]+prev[j]+prev[j+1])%mod);
            }

            int[] temp=prev;
            prev=curr;
            curr=temp;
        }

        long res=0;

        for(int i=1;i<=max;i++){
            res=(res+prev[i])%mod;
        }

        return (int)res;
    }
}