class Solution {
    public int[] getMaximumXor(int[] nums, int maximumBit) {
        int pref[]=new int[nums.length];
        pref[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            pref[i]=pref[i-1]^nums[i];
        }
        int res[]=new int[nums.length];
        int idx=0;
        for(int i=pref.length-1;i>=0;i--){
            res[idx++]=pref[i]^(int)Math.pow(2,maximumBit)-1;
        }
        return res;
    }
}