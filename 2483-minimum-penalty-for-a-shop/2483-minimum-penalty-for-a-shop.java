class Solution {
    public int bestClosingTime(String s) {
        int n=s.length();
        int pref[]=new int[n];
        int suff[]=new int[n];
        if(s.charAt(0)=='N'){
            pref[0]=1;
        }
        for(int i=1;i<n;i++){
            pref[i]=pref[i-1];
            if(s.charAt(i)=='N'){
                pref[i]++;
            }
        }
        if(s.charAt(n-1)=='Y'){
            suff[n-1]=1;
        }
        for(int i=n-2;i>=0;i--){
            suff[i]=suff[i+1];
            if(s.charAt(i)=='Y'){
                suff[i]++;
            }
        }
        int pen[]=new int[n];
        for(int i=0;i<n;i++){
            if(i==0){
                pen[i]=suff[i];
            }else{
                pen[i]=suff[i]+pref[i-1];
            }
        }
        int min=Integer.MAX_VALUE;
        int res=-1;
        for(int i=0;i<n;i++){
            if(pen[i]<min){
                min=pen[i];
                res=i;
            }
        }
        int closeafterpenalty=pref[n-1];
        return (closeafterpenalty<min)?n:res;
    }
}