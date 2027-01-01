class Solution {
    public int minAbsoluteSumDiff(int[] nums1, int[] nums2) {
        int[] sorted =nums1.clone();
        Arrays.sort(sorted);
        
        long sum=0;
        int maxImprovement=0;
        int mod = 1000000007;
        for(int i=0;i<nums1.length;i++){
            int target=nums2[i];

            int oldDifference=Math.abs(nums1[i]-target);
            sum+=oldDifference;

            int low=0;
            int high=sorted.length-1;
            while(low<=high){
                int mid=low+(high-low)/2;

                if(sorted[mid]<target){
                    low=mid+1;
                }else{
                    high=mid-1;
                }
            }
            if(low<sorted.length){
                int newDiff=Math.abs(sorted[low]-target);
                maxImprovement=Math.max(maxImprovement,oldDifference-newDiff);


            }
            if(high>=0){
                int newDiff=Math.abs(sorted[high]-target);
                maxImprovement=Math.max(maxImprovement,oldDifference-newDiff);
            }
        }
        return (int)((sum-maxImprovement)%mod);
    }
}