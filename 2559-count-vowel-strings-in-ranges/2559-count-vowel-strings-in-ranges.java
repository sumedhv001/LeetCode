class Solution {
    private boolean hasvowel(String s){
        char chst=s.charAt(s.length()-1);
        char chen=s.charAt(0);
        return ((chst=='a'||chst=='e'||chst=='i'||chst=='o'||chst=='u')&&(chen=='a'||chen=='e'||chen=='i'||chen=='o'||chen=='u'));
    }
    public int[] vowelStrings(String[] words, int[][] queries) {
        int[] pref=new int[words.length];
        if(hasvowel(words[0])){
            pref[0]=1;
        }
        for(int i=1;i<words.length;i++){
            pref[i]=pref[i-1];
            if(hasvowel(words[i])){
                pref[i]++;
            }
        }
        int[] res=new int[queries.length];
        int idx=0;
        for(int[] q:queries){
            if(q[0]==0){
                res[idx++]=pref[q[1]];
            }else{
                res[idx++]=pref[q[1]]-pref[q[0]-1];
            }
        }
        return res;
    }
}