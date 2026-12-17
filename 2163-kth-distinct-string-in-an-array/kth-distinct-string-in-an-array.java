class Solution {
    public String kthDistinct(String[] arr, int tar) {
        
        int n=arr.length;

        LinkedHashMap<String,Integer> mp=new LinkedHashMap<>();

        for(int i=0;i<n;i++){
            mp.put(arr[i],mp.getOrDefault(arr[i],0)+1);}

        int cnt=0;  
      
        for(String k:mp.keySet()){
            if(mp.get(k)==1){
                cnt++;
                if(cnt==tar){
                    return k;}
                }
        }
        return "";
}
}