class Solution {
    public int lengthOfLastWord(String s) {
        
        String[] w=s.trim().split("\\s+");
        int n=w.length;
        String ans=w[n-1];

        int res=ans.length();

        return res;
    }
}