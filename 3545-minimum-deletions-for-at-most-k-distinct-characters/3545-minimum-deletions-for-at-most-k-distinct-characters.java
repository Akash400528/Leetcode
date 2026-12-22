class Solution {
    public int minDeletion(String s, int k) {
        int[] fre=new int[26];
        for(char a:s.toCharArray())
        {
            fre[a-'a']++;
        }
        Arrays.sort(fre);int sum=0;
        for(int i=26-k-1;i>=0;i--)
        {
            sum+=fre[i];
        }return sum;
    }
}