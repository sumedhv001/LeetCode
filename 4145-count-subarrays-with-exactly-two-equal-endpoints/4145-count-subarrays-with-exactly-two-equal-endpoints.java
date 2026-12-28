class Solution {
    public int countSubarrays(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int n:nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        int res=0;
        for(int v:map.values()){
            res+=v-1;
        }
        return res;
    }
}