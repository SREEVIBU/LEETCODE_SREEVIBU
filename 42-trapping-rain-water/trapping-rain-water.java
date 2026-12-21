class Solution {
    public int trap(int[] h) {
       
       int n=h.length;
       int l=0,r=n-1,lmax=0,rmax=0,w=0;

        while(l<=r){
            if(h[l]<=h[r]){
                lmax=Math.max(lmax,h[l]);
                int curr=h[l];
                w+=(lmax-curr);
                l++;}
            else{
                rmax=Math.max(rmax,h[r]);
                int curr=h[r];
                w+=(rmax-curr);
                r--;
            }
        }
        return w;
    }

}