class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        
        int r=matrix.length;
        int c=matrix[0].length;
    
        List<Integer> ls=new ArrayList<>();

        for(int[] num:matrix){
                for(int a:num){
                    ls.add(a);
                }
        }
   Collections.sort(ls);
        return ls.get(k-1);
    }
}