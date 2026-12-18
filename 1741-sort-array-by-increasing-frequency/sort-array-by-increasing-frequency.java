class Solution {
    public int[] frequencySort(int[] nums) {
        
        int n=nums.length;

        HashMap<Integer,Integer> mp=new HashMap<>();

        for(int i=0;i<n;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);}

         List<Integer> ls=new ArrayList<>(mp.keySet());

         ls.sort((a,b)-> {
            int fre=mp.get(a)-mp.get(b);
            
            if(fre!=0){
                return fre;}
                return b.compareTo(a);});

          int[] res = new int[n];
        int idx = 0;
        for (int val : ls) {
            int count = mp.get(val);
            for (int c = 0; c < count; c++) {
                res[idx++] = val;
            }
        }

        return res;
    }
}