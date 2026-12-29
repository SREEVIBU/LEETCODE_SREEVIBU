class Solution {
    public int earliestTime(int[][] tasks) {

        int min=Integer.MAX_VALUE;

     for(int[] num:tasks){
        int ans=num[0]+num[1];
        min=Math.min(min,ans);
     }   

     return min;
    }
}