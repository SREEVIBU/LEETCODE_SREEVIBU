class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        
        int n=arr.length;

        HashMap<Integer,Integer> mp=new HashMap<>();

        for(int i=0;i<n;i++){
            mp.put(arr[i],mp.getOrDefault(arr[i],0)+1);
        }

        int cnt=0,max=Integer.MIN_VALUE;

        HashMap<Integer,Integer> cont=new HashMap<>();

        for(int val:mp.values()){

            int freCount=cont.getOrDefault(val,0)+1;

            if(freCount>1){
                return false;}
            
            cont.put(val,freCount);
             
        }

        return true;


    }

}