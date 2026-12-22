class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        List<Integer> list=new ArrayList<>(map.values());
        if(list.size()<=k){
            return 0;
        }
        Collections.sort(list);
        int res=0;
        for(int i=0;i<list.size()-k;i++){
            res+=list.get(i);
        }
        return res;
    } 
}