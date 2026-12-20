class Solution {
    public int compress(char[] chars) {
        
        int n=chars.length;

        int r=0,w=0;

        while(r<n){
            char currchar=chars[r];
            int cnt=0;

            while(r<n && chars[r]==currchar){
                r++;
                cnt++;}

            chars[w++]=currchar;

            if(cnt>1){
                for(char c:String.valueOf(cnt).toCharArray()){
                    chars[w++]=c;}
            }
        }
        return w;
       
    }
}