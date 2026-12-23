class Solution {
    public long[] findPrefixScore(int[] nums) {
        int max[]=new int[nums.length];
        max[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            max[i]=Math.max(max[i-1],nums[i]);
        }
        long conv[]=new long[nums.length];
        for(int i=0;i<nums.length;i++){
            conv[i]=nums[i]+max[i];
        }
        long res[]=new long[nums.length];
        res[0]=conv[0];
        for(int i=1;i<nums.length;i++){
            res[i]=res[i-1]+conv[i];
        }
        return res;
    }
}