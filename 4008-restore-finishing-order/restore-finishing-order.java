class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        
        int n=order.length;
        int m=friends.length;
        int k=0;

        int[] res=new int[m];

        HashMap<Integer,Integer> mp=new HashMap<>();

        for(int num:friends){
            mp.put(num,mp.getOrDefault(num,0)+1);}
        
        for(int fri:order){
            if(mp.containsKey(fri)){
                res[k++]=fri;
            }
        }

        return res;
    }
}