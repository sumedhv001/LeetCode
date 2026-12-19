class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String st="";
        for(String w:words){
            st+=w;
            if(st.equals(s)){
                return true;
            }
        }
        return false;
    }
}