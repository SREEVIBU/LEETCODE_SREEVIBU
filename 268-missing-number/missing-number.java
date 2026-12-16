class Solution {
    public int missingNumber(int[] nums) {
      int n=nums.length;

     HashMap<Integer,Integer> mp1=new HashMap<>();
     HashMap<Integer,Integer> mp2=new HashMap<>();

      for(int i=0;i<=n;i++){
        mp1.put(i,mp1.getOrDefault(i,0)+1);}

     for(int i=0;i<n;i++){
        mp2.put(nums[i],mp2.getOrDefault(nums[i],0)+1);}

    for(int k:mp1.keySet()){
        if(mp1.get(k)!=mp2.get(k)){
                return k;}
    }
       return -1; 
      
    }
}