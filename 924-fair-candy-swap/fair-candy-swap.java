class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int sumA=0;
        int sumB=0;
        HashSet<Integer> bob=new HashSet<>();
        for(int num:aliceSizes){
            sumA+=num;
        }
        for(int num:bobSizes){
          sumB+=num;
          bob.add(num);
        }

        int diff=(sumB-sumA)/2;

        for(int x:aliceSizes){
            int y=x+diff;
            if(bob.contains(y)){
                return new int[]{x,y};
            }
        }
       return new int[]{-1,-1};
        
    }
}