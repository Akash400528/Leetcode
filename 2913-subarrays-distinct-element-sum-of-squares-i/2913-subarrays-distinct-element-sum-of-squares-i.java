class Solution {
    public int sumCounts(List<Integer> nums) {
        int s=0;
        for(int i=0;i<nums.size();i++)
        {
           
            for(int j=0;j<nums.size();j++)
            {
                if((j+i)<nums.size())
                {
                int g=fact(nums,j,(j+i)+1);
                s=s+(g*g);
            }
        }
        
    }return s;}static int fact(List<Integer> nums,int a,int b)
    {
        List<Integer> list=new ArrayList<>();
        for(int i=a;i<b;i++)
        {
            if(!list.contains(nums.get(i)))
            {
            list.add(nums.get(i));
            }
        }
        return list.size();


    }
}