class Solution {
    public long findPermutationDifference(String s, String t) {
        HashMap<Character,Queue<Integer>> map1=new HashMap<>();
        HashMap<Character,Queue<Integer>> map2=new HashMap<>();
        int m=s.length();
        int n=t.length();
        for(int i=0;i<m;i++){
            char ch=s.charAt(i);
            map1.putIfAbsent(ch,new LinkedList<>());
            map1.get(ch).offer(i);
        }
        for(int i=0;i<n;i++){
            char ch=t.charAt(i);
            map2.putIfAbsent(ch,new LinkedList<>());
            map2.get(ch).offer(i);
        }
        long res=0;
        for(char c:map1.keySet()){
            Queue<Integer> q1=map1.get(c);
            Queue<Integer> q2=map2.get(c);
            while(!q1.isEmpty()&&!q2.isEmpty()){
                res+=Math.abs(q1.poll()-q2.poll());
            }
        }
        return res;
    }
}