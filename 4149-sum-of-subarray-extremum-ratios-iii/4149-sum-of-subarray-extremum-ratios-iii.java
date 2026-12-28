class Solution {
    public long extremumRatioSum(int[] nums) {
        long res=0;
        int prev=nums[0];
        long len=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=prev){
                prev=nums[i];
                if(len==1){
                    res++;
                }else{
                    res+=(long)(len*(len+1)/2);
                }
                len=1;
            }else{
                len++;
            }
        }
        if(len==1){
            res++;
        }else{
            res+=(long)(len*(len+1)/2);
        }
        return res;
    }
}