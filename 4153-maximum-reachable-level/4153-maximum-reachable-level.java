class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(t>0){
            
            if((x>=70&&t<slowRate)||(x<70&&t<fastRate)){
                break;
            }
            if(x<70){
                t-=fastRate;
            }else{
                t-=slowRate;
            }
            x++;
            if(x>100){
                return 100;
            }
        }
        return x;
    }
}