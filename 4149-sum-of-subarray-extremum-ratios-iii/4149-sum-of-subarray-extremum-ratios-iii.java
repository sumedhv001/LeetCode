class Solution {
    public long extremumRatioSum(int[] nums) {
        long res=0;
        List<Long> list=new ArrayList<>();
        int prev=nums[0];
        long len=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=prev){
                prev=nums[i];
                list.add(len);
                len=1;
            }else{
                len++;
            }
        }
        list.add(len);
        for(long k:list){
            if(k==1){
                res++;
            }else{
                res+=(long)(k*(k+1)/2);
            }
        }
        return res;
    }
}