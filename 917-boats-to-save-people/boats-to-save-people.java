class Solution {
    public int numRescueBoats(int[] nums, int lim) {

        Arrays.sort(nums);
        
        int n=nums.length;

        int l=0;
        int r=n-1;
        int cnt=0;

        while(l<=r){
            if(nums[l]+nums[r]<=lim){
                l++;}
                r--;
                cnt++;
           
        }
        return cnt;
    }
}