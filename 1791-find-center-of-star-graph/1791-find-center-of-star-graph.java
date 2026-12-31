class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length+1;
        int[] arr=new int[n+1];
        for(int e[]:edges){
            arr[e[0]]++;
            arr[e[1]]++;
        }
        for(int i=1;i<=n;i++){
            if(arr[i]>1){
                return i;
            }
        }
        return -1;
    }
}