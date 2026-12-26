class Solution {
    public List<String> summaryRanges(int[] nums) {
        
        List<String> res=new ArrayList<>();
        int n=nums.length;

        for(int i=0;i<n;i++){
            int star=nums[i];

            while(i+1<n && nums[i+1]==nums[i]+1){
                i++;}

            int end=nums[i];
            if(star==end){
                res.add(String.valueOf(star));}
            else{
                res.add(star+"->"+end);}
        }
        return res;
    }
}