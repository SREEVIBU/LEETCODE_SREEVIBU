class Solution {
    public String mostCommonWord(String p, String[] b) {

        String[] s=p.toLowerCase().split("[^a-z]+");
        int n=s.length;

        

        HashMap<String,Integer> mp=new HashMap<>();

        for(int i=0;i<n;i++){
            mp.put(s[i],mp.getOrDefault(s[i],0)+1);}

        int m=b.length;

        for(int i=0;i<m;i++){
            mp.remove(b[i]);}

        int max=Collections.max(mp.values());

        for(String k:mp.keySet()){
            if(mp.get(k)==max){
                return k;}
        }
        return "";
    }
}