class Solution {
    public String getHint(String secret, String guess) {
        Map<Integer,Character> map=new HashMap<>();
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<secret.length();i++)
        {
            if(secret.charAt(i)==guess.charAt(i))
            {
                list.add(i);
            }
        }
        StringBuilder a=new StringBuilder(secret);
        StringBuilder b=new StringBuilder(guess);
        int c=0;
        for(int i=0;i<a.length();i++)
        {
            for(int j=0;j<b.length();j++)
            {
                if(a.charAt(i)==b.charAt(j)&&!list.contains(i)&&!list.contains(j))
                {
                    c++;
                    a.replace(i,i+1,"*");
                    b.replace(j,j+1,"$");
                }
            }
        }



        String p="";
        p+=String.valueOf(list.size());
        p+="A";
        p+=String.valueOf(c);
        p+="B";
        return p;}}
