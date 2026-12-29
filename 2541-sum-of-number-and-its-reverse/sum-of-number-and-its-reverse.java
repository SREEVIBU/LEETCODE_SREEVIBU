class Solution {
    public boolean sumOfNumberAndReverse(int num) {
        
       for(int i=0;i<=num;i++){
        int rev = Integer.parseInt(new StringBuilder(String.valueOf(i)).reverse().toString());
        if(i+rev==num){
        return true;}
       }

       return false;
    }
}