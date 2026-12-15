class Solution {
    public String frequencySort(String s) {
        
        int n=s.length();

        HashMap<Character,Integer> mp=new HashMap<>();

        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            mp.put(c,mp.getOrDefault(c,0)+1);}

        List<Character> ls=new ArrayList<>(mp.keySet());

        ls.sort((a,b) -> mp.get(b)-mp.get(a));

        StringBuilder sd=new StringBuilder();

        for(char ch:ls){
            int fre=mp.get(ch);
            for(int i=0;i<fre;i++){
                sd.append(ch);}
        }

        return sd.toString();
    }
}