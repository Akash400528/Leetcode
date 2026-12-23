class Solution {
    public String reverseWords(String s) {
        String[] st=s.split(" ");
        String g="";
        for(String a:st)
        {
            StringBuilder m=new StringBuilder(a);
            m.reverse();
            String l=new String(m);
            g+=l;
           
            g+=" ";
        }return g.trim();}}
        
    