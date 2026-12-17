class Solution {
    public int countSubstrings(String s) {
        int c=0;
        for(int i=0;i<s.length();i++)
        {
             for(int j=0;j<s.length();j++)
             {
                if((j+i)<s.length())
                {
                String g=s.substring(j,(j+i)+1);
                int k=fact(g);
                c+=k;
             }
        }
        
    }
    return c;}
    static int fact(String l)
    {
        StringBuilder a=new StringBuilder(l);
        a.reverse();
        String m=new String(a);
        if(m.equals(l))
        {
            return 1;
        }
        return 0;
    }
}