class Solution {
    public int numberOfSubstrings(String s) {
        
        int n=s.length();
        int cnt=0;

        int[] ls={-1,-1,-1};

        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            ls[c-'a']=i;

            if(ls[0]!=-1 && ls[1]!=-1 && ls[2]!=-1){
                cnt=cnt+1+Math.min(Math.min(ls[1],ls[0]),ls[2]);
            }
        }
        return cnt;
    }
}