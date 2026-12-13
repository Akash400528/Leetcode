class Solution {
    public String replaceDigits(String s) {
        String a="";
        for(int i=0;i<s.length();i++)
        {
            if(i%2==1)
            {
               int p=Integer.parseInt(String.valueOf(s.charAt(i)));
               char l=s.charAt(i-1);
               char o=(char)(l+p);
               a+=o;
            }else{
                a+=s.charAt(i);
            }
        }return a;
    }}
