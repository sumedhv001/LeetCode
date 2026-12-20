class Solution {
    public int countTriplets(int[] arr) {
        int pref[]=new int[arr.length];
        pref[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            pref[i]=pref[i-1]^arr[i];
        }
        int count=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                int a=i;
                int b=j;
                if(a==0){
                    for(int k=a+1;k<=b;k++){
                        int xor1=pref[k-1];
                        int xor2=pref[b]^pref[k-1];
                        if(xor1==xor2){
                            count++;
                        }
                    }
                }else{
                    for(int k=a+1;k<=b;k++){
                        int xor1=pref[k-1]^pref[a-1];
                        int xor2=pref[b]^pref[k-1];
                        if(xor1==xor2){
                            count++;
                        }
                    }
                }
            }
        } 
        return count;
    }
}