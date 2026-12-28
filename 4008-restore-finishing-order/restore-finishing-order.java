class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        
        int n=order.length;
        int m=friends.length;
        int k=0;

        int[] res=new int[m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(friends[j]==order[i]){
                    res[k++]=order[i];}
            }
        }

        return res;
    }
}