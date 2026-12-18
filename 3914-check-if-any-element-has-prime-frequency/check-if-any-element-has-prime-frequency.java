class Solution {
    public boolean checkPrimeFrequency(int[] nums) {
        
        int n=nums.length;

        HashMap<Integer,Integer> mp=new HashMap<>();

        for(int i=0;i<n;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);}

        for(int k:mp.keySet()){
            if(isPrime(mp.get(k))){
                return true;}
        }
                
        return false;
        
    }

    public boolean isPrime(int num){
        if(num<=1) return false;

        for(int i=2;i*i<=num;i++){
            if(num%i==0){
                return false;}
        }

        return true;
    }
}