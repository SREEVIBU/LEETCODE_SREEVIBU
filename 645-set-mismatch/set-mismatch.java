class Solution {
    public int[] findErrorNums(int[] nums) {

        int n=nums.length;

        HashMap<Integer,Integer> mp=new HashMap<>();

        for(int i=0;i<n;i++){
          mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);}

       int dup = -1;
        int missing = -1;

        for (int i = 1; i <= n; i++) {
            int freq = mp.getOrDefault(i, 0);
            if (freq == 2) {
                dup = i;
            } else if (freq == 0) {
                missing = i;
            }
        }

        return new int[]{dup, missing};
    }
}