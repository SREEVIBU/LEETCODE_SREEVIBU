class Solution {
    public int getLeastFrequentDigit(int n) {

    HashMap<Integer,Integer> mp=new HashMap<>();
    int t=n,ans=0;
    int min=Integer.MAX_VALUE;
        
        while(t>0){
           int s=t%10;
            t=t/10;
           mp.put(s,mp.getOrDefault(s,0)+1);}

        for(Map.Entry<Integer, Integer> entry : mp.entrySet()) {
                if(entry.getValue() < min) {
                     min = entry.getValue();
                     ans = entry.getKey();}
            }

        return ans;
    }
}