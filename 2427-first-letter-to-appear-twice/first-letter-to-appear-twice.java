class Solution {
    public char repeatedCharacter(String s) {

        int n=s.length();

        HashMap<Character,Integer> mp=new HashMap<>();

        for(char c:s.toCharArray()){
         int cnt=mp.getOrDefault(c,0)+1;

         if(cnt==2){
            return c;}
         mp.put(c,cnt);

        }

      return ' ';
    }
}