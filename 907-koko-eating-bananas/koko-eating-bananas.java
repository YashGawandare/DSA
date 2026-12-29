class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n =piles.length;
        int start = 1;
        int i=0;
        int end=0;
        for(int p : piles){
            end=Math.max(p,end);
        }
        while(start<=end){
            long hours=0;
            int k = start+(end-start)/2;
            for(i =0;i<n;i++){
            hours+=((piles[i]+k-1)/k);
            }
            if(hours>h){
                start=k+1;
            }
            else{
                end=k-1;
            }
        }
        return start;
    }
}