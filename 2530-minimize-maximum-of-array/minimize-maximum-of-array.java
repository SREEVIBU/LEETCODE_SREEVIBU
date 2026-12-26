class Solution {
    public int minimizeArrayValue(int[] nums) {
        long prefixSum = 0;
        long ans = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];
            long avgCeil = (prefixSum + i) / (i + 1);
            if (avgCeil > ans) {
                ans = avgCeil;
            }
        }

        return (int) ans;
    }
}