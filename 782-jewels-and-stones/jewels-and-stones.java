class Solution {
    public int numJewelsInStones(String j, String s) {
        
        HashMap<Character,Integer> mp=new HashMap<>();

        int n=j.length();
        int m=s.length();
        int sum=0;

        for(char c:s.toCharArray()){
            mp.put(c,mp.getOrDefault(c,0)+1);
        }

        for(int i=0;i<n;i++){
            char a=j.charAt(i);
            if(mp.containsKey(a)){
                sum+=mp.get(a);}
        }

        return sum;
    }
}