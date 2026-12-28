class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq=new int[26];
        for(char c:word.toCharArray()){
            freq[c-'a']++;
        }
        int res=0;
        for(int i=0;i<chars.length();i++){
            res+=Math.min(freq[chars.charAt(i)-'a'],limits[i]);
        }
        return res;
    }
}