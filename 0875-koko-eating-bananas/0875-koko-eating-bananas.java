class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low=1;
        int high=0;
        for(int pile:piles){
            if(pile>high){
                high=pile;
            }
        }
        int ans=high;
        while(low<=high){
            int mid=low+(high-low)/2;
            long total_hours=0;
            for(int pile:piles){
                total_hours=total_hours+pile/mid;
                if(pile % mid!=0){
                    total_hours++;
                }
            }
            if(total_hours<=h){
                ans=mid;
                high=mid-1;

            }else{
                low=mid+1;
            }

        }
        return ans;
    }
}