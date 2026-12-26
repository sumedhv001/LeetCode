class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res=new ArrayList<>();
        boolean a[]=new boolean[101];
        for(int k:bulbs){
            a[k]=!a[k];
        }
        for(int i=0;i<a.length;i++){
            if(a[i]){
                res.add(i);
            }
        }
        return res;
    }
}