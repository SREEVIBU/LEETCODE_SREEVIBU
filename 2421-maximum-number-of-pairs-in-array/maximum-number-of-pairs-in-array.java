class Solution {
    public int[] numberOfPairs(int[] nums) {
        
        int n=nums.length;
        int cntp=0,cntl=0;
        int[] arr=new int[2];

        HashMap<Integer,Integer> mp=new HashMap<>();

        for(int i=0;i<n;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);}

        for(int v:mp.values()){
          cntp+=v/2;
          cntl+=v%2; 
        }
        arr[0]=cntp;
        arr[1]=cntl;

        return arr;

    }
}