class Solution {
    public int findNumbers(int[] nums) {
        
        int n=nums.length;
        int cnt=0,even=0;

        for(int i=0;i<n;i++){
            int t=nums[i];
            cnt=0;
            while(t>0){
                 t=t/10;
                cnt++;}

            if(cnt%2==0){
                even++;}
        }

        return even;
    }
}