class Solution {
    public void sortColors(int[] nums) {
        
        int n=nums.length;

        for(int i=0;i<n;i++){

            int j=i;

            while(j>0 && nums[j-1]>=nums[j]){
                int t=nums[j-1];
                nums[j-1]=nums[j];
                nums[j]=t;
                j--;}

        }

    }
}