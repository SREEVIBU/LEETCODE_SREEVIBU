class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

    
     HashMap<Integer,Integer> mp=new HashMap<>();

     for(int num:bulbs){
        mp.put(num,mp.getOrDefault(num,0)+1);}

    List<Integer> ls=new ArrayList<>();


    for(int k:mp.keySet()){
        if(mp.get(k)%2!=0){
            ls.add(k);}
    } 
    Collections.sort(ls);
    return ls;  
    }
}