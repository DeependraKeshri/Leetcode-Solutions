class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int s=1, e=Integer.MIN_VALUE;
        for(int i=0; i<piles.length; i++){
            if(piles[i]>e)e=piles[i];
        }
        int ans=e;
        while(s<=e){
            int m=s+(e-s)/2;
            long c=0;
            for(int i=0; i<piles.length; i++){
                int val=(int)Math.ceil((double)piles[i]/m);
                c+=val;
            }
            if(c>h){
                s=m+1;
            }else{
                e=m-1;
                ans=m;
            }
        }
        return ans;
    }
}