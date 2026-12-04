class Solution {
    public int firstMatchingIndex(String s) {
        if(s.length()==1)
        {
            return 0;
        }
        int l=0;
        int r=s.length()-1;
        int c=-1;
        while(l<=r)
        {
            if(s.charAt(l)==s.charAt(r))
            {
                c=l;
                break;

            }
            l++;r--;
        }
        
        return c;}}

        
    