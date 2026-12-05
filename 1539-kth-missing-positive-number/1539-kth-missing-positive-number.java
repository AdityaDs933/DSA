class Solution {
    public int findKthPositive(int[] arr, int k) {
        int idx=0;
        int num=1;
        ArrayList<Integer> missing=new ArrayList<>();
        while(missing.size()<k){
            if(idx<arr.length && arr[idx]==num){
                idx++;
            }else{
                missing.add(num);
            }
            num++;
        }
        return missing.get(k-1);
    }
}