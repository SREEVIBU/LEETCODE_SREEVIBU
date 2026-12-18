class Solution {
    public boolean isPalindrome(String s) {
     
     String t=s.toLowerCase().replaceAll("[^a-z0-9]","");

     int n=t.length();
     int i=0,j=n-1;

     while(i<=j){
        if(t.charAt(i)!=t.charAt(j)){
                return false;}
                i++;
                j--;
     }

     return true;
        
    }
}