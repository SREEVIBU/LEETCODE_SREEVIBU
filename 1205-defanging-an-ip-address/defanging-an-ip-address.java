class Solution {
    public String defangIPaddr(String a) {

        int n=a.length();
        String s="";

        for(int i=0;i<n;i++){
            if(a.charAt(i)=='.'){
                s+="[.]";}
                else{
            s+=a.charAt(i);
                }
        }
    
     return s;
    }

}