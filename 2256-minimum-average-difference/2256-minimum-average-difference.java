class Solution {
    public int minimumAverageDifference(int[] nums) {
        long pref[]=new long[nums.length];
        pref[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            pref[i]=pref[i-1]+nums[i];
        }
        long min=Long.MAX_VALUE;
        long diffarr[]=new long[nums.length];
        for(int i=0;i<nums.length;i++){
            long leftavg=pref[i]/(i+1);
            long rightavg=(pref[nums.length-1]-pref[i])/((nums.length-i-1)==0?1:(nums.length-i-1));
            long diff=Math.abs(leftavg-rightavg);
            diffarr[i]=diff;
            min=Math.min(min,diff);
        }
        for(int i=0;i<diffarr.length;i++){
            if(diffarr[i]==min){
                return i;
            }
        }
        return -1;
    }
}