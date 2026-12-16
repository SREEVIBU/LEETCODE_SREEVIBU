class Solution {
    public int maxDifference(String s) {
        int n=s.length();
        HashMap<Character,Integer> mp=new HashMap<>();
        int mineven=Integer.MAX_VALUE;
        int maxodd=Integer.MIN_VALUE;

      for(int i=0;i<n;i++){
        char c=s.charAt(i);
            mp.put(c,mp.getOrDefault(c,0)+1);}

     for(int val:mp.values()){
        if(val%2==0){
            mineven=Math.min(mineven,val);}
        else{
            maxodd=Math.max(maxodd,val);}
     }

     return maxodd-mineven;
    }
}