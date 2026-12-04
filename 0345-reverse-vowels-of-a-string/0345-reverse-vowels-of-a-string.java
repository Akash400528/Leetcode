class Solution {
    public String reverseVowels(String s) {
        char[] arr=s.toCharArray();
        int l=0;
        int r=s.length()-1;
        while(l<r)
        {
            while(l<r&&"aeiouAEIOU".indexOf(arr[l])==-1)
            {
                l++;
            }
             while(l<r&&"aeiouAEIOU".indexOf(arr[r])==-1)
            {
                r--;
            }
            char t=arr[l];
            arr[l]=arr[r];
            arr[r]=t;
            l++;r--;
        }
        return new String(arr);


        
    }
}