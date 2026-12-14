class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int[] arr=new int[k];
        for(int i=0;i<k;i++)
        {
            arr[i]=fact(map);
        }return arr;}
        static int fact(Map<Integer,Integer> map)
        {
            int j=0;
            int max=0;
            for(int h:map.values())
            {
                if(h>max)
                {
                    max=h;
                }
            }
            for(Map.Entry<Integer,Integer> p:map.entrySet())
            {
               if(max==p.getValue())
               {
                j=p.getKey();
                break;
               }
            }
            map.remove(j);return j;
        }}