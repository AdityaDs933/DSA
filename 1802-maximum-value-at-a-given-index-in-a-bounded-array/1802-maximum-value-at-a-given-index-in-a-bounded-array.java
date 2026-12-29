class Solution {
    public int maxValue(int n, int index, int maxSum) {
        int low=1;
        int high=maxSum-n+1;
        while(low<high){
            int mid=low+(high-low+1)/2;

            long leftSum=sideSum(mid,index);
            long rightSum=sideSum(mid,n-index-1);
            long totalSum=leftSum+mid+rightSum;
            if(totalSum<=maxSum){
                low=mid;
            }else{
                high=mid-1;
            }
            
        }
        return low;
    }
    private long sideSum(long target,long length){
        long count=Math.min(target-1,length);
        long first=target-1;
        long last=target-count;
        long apSum=count*(first+last)/2;
        long extraOnes=length-count;
        return apSum + extraOnes;
    }
}