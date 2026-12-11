class Solution {
    public int strStr(String haystack, String needle) {
        int n=-1;
        for(int i=0;i<haystack.length()-(needle.length()-1);i++)
        {
            String a=haystack.substring(i,(needle.length()+i));
            if(a.equals(needle))
            {
                n=i;
                break;
            }
        }return n;
    }
}