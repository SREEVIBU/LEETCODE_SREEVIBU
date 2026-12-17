class Solution {
    public List<String> topKFrequent(String[] w, int k) {
        int n=w.length;

        LinkedHashMap<String,Integer> mp=new LinkedHashMap<>();

        for(int i=0;i<n;i++){
            mp.put(w[i],mp.getOrDefault(w[i],0)+1);}

    
        List<String> ls=new ArrayList<>(mp.keySet());
        List<String> nls=new ArrayList<>(k);
        
        
        //ls.sort((a,b) -> mp.get(b)-mp.get(a));

        ls.sort((a, b) -> {
               int freqCompare = mp.get(b) - mp.get(a);

               if (freqCompare != 0) {
               return freqCompare;}
               
                 return a.compareTo(b);});

        for(int i=0;i<k;i++){
            nls.add(i,ls.get(i));
        }

        return nls;
    }

}