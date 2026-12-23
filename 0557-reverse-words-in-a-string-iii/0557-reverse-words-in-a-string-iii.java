class Solution {
    public String reverseWords(String s) {
        String[] st=s.split(" ");
        String g="";
        for(int i=0;i<st.length;i++)
        {
            
            StringBuilder m=new StringBuilder(st[i]);
            m.reverse();
            String l=new String(m);
            g+=l;
            if(i<st.length-1)
            g+=" ";
        }return g;}}
        
    