class Solution {
    public int searchInsert(int[] nums, int target) {

      int n=nums.length;

      int[] res=new int[n+1];
      

      for(int i=0;i<n;i++){
        res[i]=nums[i];}

    res[n]=target;

    Arrays.sort(res);
    int ans=0;

    for(int i=0;i<n+1;i++){
        if(res[i]==target){
            ans=i;
            break;}
    }

    return ans; 
    }
}