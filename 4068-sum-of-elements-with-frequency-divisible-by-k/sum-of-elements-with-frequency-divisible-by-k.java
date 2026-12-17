class Solution {
    public int sumDivisibleByK(int[] nums, int k) {
        
        int n=nums.length;
        int sum=0;

        HashMap<Integer,Integer> mp=new HashMap<>();

        for(int i=0;i<n;i++){
        mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);}

        for(int ky:mp.keySet()){
            if(mp.get(ky)%k==0){
                sum+=ky*mp.get(ky);}
        }
        return sum;
        
    }
}