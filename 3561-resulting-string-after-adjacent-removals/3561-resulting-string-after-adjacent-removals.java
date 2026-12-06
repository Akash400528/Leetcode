class Solution {
    public String resultingString(String s) {
        
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            if(!st.isEmpty())
            {

            char t=s.charAt(i);
            char j=st.peek();
            int d=Math.abs(t-j);
            if(d==1||d==25)
            {
                st.pop();
                continue;
            }}
            st.push(s.charAt(i));

        } 
        
        StringBuilder p=new StringBuilder();
        while(!st.isEmpty())
        {
            p.append(String.valueOf(st.pop()));
        }
        return new String(p.reverse());

    }
}