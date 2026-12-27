class Solution {
    public int minimizeSum(int[] nums) {
        
        int n=nums.length;
        Arrays.sort(nums);

        int droplar=nums[n-3]-nums[0];
        int dropmid=nums[n-2]-nums[1];
        int dropsma=nums[n-1]-nums[2];

        return Math.min(droplar,Math.min(dropmid,dropsma));
    }
}