class Solution {
    public String replaceDigits(String s) {
        char c[]=s.toCharArray();
        for(int i=1;i<s.length();i=i+2){
            char curr=c[i-1];
            int n=(int)c[i]-'0';
            c[i]=(char)(curr+n);
        }
        return new String(c);
    }
}