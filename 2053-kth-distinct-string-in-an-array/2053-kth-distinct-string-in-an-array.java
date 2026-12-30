class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> map=new LinkedHashMap<>();
        for(String s:arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        List<String> list=new ArrayList<>();
        for(String s:map.keySet()){
            if(map.get(s)==1){
                list.add(s);
            }
        }
        if(list.size()==0||list.size()<k-1){
            return new String();
        }
        return list.get(k-1);
    }
}