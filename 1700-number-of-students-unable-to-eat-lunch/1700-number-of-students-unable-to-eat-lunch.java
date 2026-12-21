class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q=new LinkedList<>();
        Stack<Integer> st=new Stack<>();
        int[] arr=new int[sandwiches.length];
        int k=0;
        for(int i=sandwiches.length-1;i>=0;i--)
        {
            arr[k]=sandwiches[i];k++;
        }
        for(int a:arr)
        {
            st.push(a);
        }
        
        for(int b:students)
        {
            q.offer(b);
        }
        int c=0;
       while(!st.isEmpty()&&!q.isEmpty())
       {
          
          if(q.peek()==st.peek())
          {
            q.poll();
            st.pop();
            c=0;
          }
          else{
            int p=q.peek();
            q.poll();
            q.offer(p);
            c++;
          }
          if(c==q.size())break;
       }return q.size();}}
        
    