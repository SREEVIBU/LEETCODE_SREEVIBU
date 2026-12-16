class Solution {
    public char nextGreatestLetter(char[] l, char t) {
        int n=l.length;
        int lo=0;
        int hi=n-1;
        char ans=l[0];

        while(lo<=hi){
            int mid=lo+(hi-lo)/2;

            if(l[mid]>t){
                ans=l[mid];
                hi=mid-1;}
            else{
                lo=mid+1;}
        }
        return ans;
    }
}