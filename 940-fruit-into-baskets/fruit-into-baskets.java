class Solution {
    public int totalFruit(int[] fru) {
        int n=fru.length;
        int l=0,r=0,len=0,maxlen=0;

        HashMap<Integer,Integer> mp=new HashMap<>();

        while(r<n){

            mp.put(fru[r],mp.getOrDefault(fru[r],0)+1);

            if(mp.size()>2){
                mp.put(fru[l],mp.getOrDefault(fru[l],0)-1);
                if(mp.get(fru[l])==0) mp.remove(fru[l]);
                l++;
            }

            if(mp.size()<=2){
                len=r-l+1;
                maxlen=Math.max(len,maxlen);}

            r++;
        }
            return maxlen;
        
    }
}