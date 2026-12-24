class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] boundary=new int[n+1];
        for(int[] k:bookings){
            boundary[k[0]-1]+=k[2];
            boundary[k[1]]-=k[2];
        }
        int[] res=new int[n];
        res[0]=boundary[0];
        for(int i=1;i<n;i++){
            res[i]=res[i-1]+boundary[i];
        }
        return res;
    }
}