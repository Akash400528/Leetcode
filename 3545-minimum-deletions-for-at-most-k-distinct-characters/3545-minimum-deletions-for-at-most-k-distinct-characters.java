class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        List<Integer> list=new ArrayList<>();
        for(int a:map.values())
        {
            list.add(a);
        }
        Collections.sort(list);
        Collections.reverse(list);
        if(list.isEmpty())
        {
            return 0;
        }int sum=0;
        for(int i=0;i<list.size();i++)
        {
            if(i>=k)
            {
sum+=list.get(i);
            }
        }return sum;
        
    }
}