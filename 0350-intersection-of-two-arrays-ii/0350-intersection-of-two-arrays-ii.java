class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        ArrayList<Integer> set=new ArrayList<>();
        ArrayList<Integer> commonSet=new ArrayList<>();

        for(int num: nums1){
            set.add(num);
        }
        for(int num:nums2){
            if(set.contains(num)){
                commonSet.add(num);

                set.remove(Integer.valueOf(num));
            }
        }
        int[] result=new int[commonSet.size()];
        int idx=0;
        for(int num:commonSet){
            result[idx++]=num;
        }
        return result;
    }
}