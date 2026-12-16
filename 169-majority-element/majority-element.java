class Solution {
    public int majorityElement(int[] nums) {
        
        int n=nums.length;
        int num=0;
        int max=Integer.MIN_VALUE;

        HashMap<Integer,Integer> mp=new HashMap<>();

        for(int i=0;i<n;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);}

        for(int k:mp.keySet()){
            if(mp.get(k)>n/2){
                num=k;}
            }

        return num;
    }
}