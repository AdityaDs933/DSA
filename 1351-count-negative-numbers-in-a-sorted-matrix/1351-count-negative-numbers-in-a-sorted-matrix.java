class Solution {
    public int countNegatives(int[][] grid) {
        int count=0;
        int m=grid.length;
        int n=grid[0].length;

        int left=n-1;
        int down=0;
        while(left>=0 && down<m){
            if(grid[down][left]<0){
                count=count+(m-down);
                left--;
            }else{
                down++;
            }
        }
        return count;
    }
}