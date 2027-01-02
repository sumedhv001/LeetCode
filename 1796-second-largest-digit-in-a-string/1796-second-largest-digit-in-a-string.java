class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                set.add((int)(s.charAt(i)-'0'));
            }
        }
        List<Integer> list=new ArrayList<>();
        for(int i:set){
            list.add(i);
        }
        Collections.sort(list);
        if(list.size()<2){
            return -1;
        }
        return list.get(list.size()-2);
    }
}