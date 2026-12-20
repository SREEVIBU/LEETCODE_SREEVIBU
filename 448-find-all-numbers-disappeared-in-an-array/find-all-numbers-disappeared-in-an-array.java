class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n=nums.length;

        HashMap<Integer,Integer> mp=new HashMap<>();
        ArrayList<Integer> ls=new ArrayList<>();

        for(int i=0;i<n;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);}

        int cnt=1;

        for(int i=1;i<=n;i++){
            if(!mp.containsKey(i)){
                ls.add(i);
            }
        }
        return ls;
    }
}