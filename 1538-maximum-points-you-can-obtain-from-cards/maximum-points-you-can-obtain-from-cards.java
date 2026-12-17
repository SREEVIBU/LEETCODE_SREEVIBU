class Solution {
    public int maxScore(int[] cp, int k) {
       
       int n=cp.length;

       int l=k-1,r=n-1;
       int sum=0;

       for(int i=0;i<k;i++){
        sum+=cp[i];}

        int ans=sum;

        while(l>=0){
            sum-=cp[l];
            sum+=cp[r];
            
            r--;l--;
            ans=Math.max(ans,sum);
        }

        return ans;
    }
}