class Solution {
    public String replaceDigits(String s) {
        String a="";
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='0')
            {
               a+=s.charAt(i-1);
continue;
            }
            int p="123456789".indexOf(s.charAt(i));
            if(p!=-1)
            {

                int n=p+1;
                char l=s.charAt(i-1);
                char k=(char)(l+n);
                String f=String.valueOf(k);
                a+=f;
            }
            else{
                a+=s.charAt(i);
            }
        }return a;
        

    }
}