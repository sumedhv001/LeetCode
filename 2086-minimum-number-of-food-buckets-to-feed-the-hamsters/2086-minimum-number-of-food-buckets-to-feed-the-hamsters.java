class Solution {
    public int minimumBuckets(String hamsters) {
        int count=0;
        for(int i=0;i<hamsters.length();i++){
            if(hamsters.charAt(i)=='.'){
                continue;
            }
            if(i+1<hamsters.length()&&hamsters.charAt(i+1)=='.'){
                count++;
                i=i+2;
            }else if(i>0&&hamsters.charAt(i-1)=='.'){
                count++;
            }else{
                return -1;
            }
        }
        return count;
    }
}