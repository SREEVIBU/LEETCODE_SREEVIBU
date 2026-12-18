class Solution {
    public boolean checkAlmostEquivalent(String w1, String w2) {
        
        int n=w1.length();
        
        HashMap<Character,Integer> mp1=new HashMap<>();
        HashMap<Character,Integer> mp2=new HashMap<>();

        for(int i=0;i<n;i++){
           char c1=w1.charAt(i);
            char c2=w2.charAt(i);

            mp1.put(c1,mp1.getOrDefault(c1,0)+1);
            mp2.put(c2,mp2.getOrDefault(c2,0)+1);
        }

       for (char c = 'a'; c <= 'z'; c++) {
            int diff = Math.abs(mp1.getOrDefault(c, 0) - mp2.getOrDefault(c, 0));
            if (diff > 3) {
                return false;
            }
        }

        return true;
    }
}