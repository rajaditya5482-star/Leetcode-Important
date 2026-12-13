class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int time = -5 ;
        int bobposition = numChildren+1;
        while(bobposition>0){
             if(numAdults<=0){
                bobposition-=4;
            }
            if(numAdults>0){
                numAdults-=4;
                if(numAdults<0)
                    bobposition-=Math.abs(numAdults);
            }

            bobposition-=8;
            time+=5;
        }
        return time;
    }
}