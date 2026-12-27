class Solution {
    public int minSwaps(int[] nums) {

        int n=nums.length;
        int totalone=0;
        int totalzero=0;

        for(int num:nums){
            if(num==1){
                totalone++;}
        }

        for(int i=0;i<totalone;i++){
            if(nums[i]==0){
                totalzero++;}
        }

        int minzero=totalzero;
        
        if(totalone==1) return 0;

        for(int i=1;i<n;i++){
            if(nums[i-1]==0){
                totalzero--;}
            if(nums[(i+totalone-1)%n]==0){
                totalzero++;}

            minzero=Math.min(minzero,totalzero);
        }
        return minzero;
    }
}