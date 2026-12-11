class Solution {
    public int findMin(int[] nums) {
        int l=0;
        int high=nums.length-1;
        int ans=nums[0];
        while(l<high){
            int mid=l+(high-l)/2;
            if(nums[mid]>nums[high]){
                l=mid+1;
            }else{
                high=mid;
            }
        }
        
        return nums[l];
    }
}