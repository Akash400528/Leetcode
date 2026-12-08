class Solution {
    public boolean repeatedSubstringPattern(String s) {
        
        String a=s+s;
        String j=a.substring(1,a.length()-1);
        return j.contains(s);}}