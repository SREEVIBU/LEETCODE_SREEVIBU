class Solution {
    public int totalFruit(int[] fru) {
        int n=fru.length;
        int ans=0,l=0;

        HashMap<Integer,Integer> mp=new HashMap<>();

        for(int r=0;r<n;r++){
            mp.put(fru[r],mp.getOrDefault(fru[r],0)+1);
            while(mp.size()>2){
                mp.put(fru[l],mp.get(fru[l])-1);
                if(mp.get(fru[l])==0){
                    mp.remove(fru[l]);
                    }
                    l++;}
            ans=Math.max(ans,r-l+1);}
        
      return ans;
    }
}