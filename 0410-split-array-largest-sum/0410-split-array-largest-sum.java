class Solution {
    public int splitArray(int[] arr, int k) 
    {
        if(k>arr.length)
            return 0;
       int low = 1;
       int high = 0;
       for(int x:arr)
        high+=x;
       int ans = 0;
       while(low<=high)
       {
           int mid = (low+high)/2;
           int cnt = 1;
           int sum = 0;
           int max = 0;
           for(int i=0;i<=arr.length;i++)
           {
               if(i<arr.length&&sum+arr[i]<=mid)
               {
                   sum+=arr[i];
               }
               else
               {
                   max = Math.max(sum,max);
                   if(i<arr.length)
                   {
                        sum=arr[i];
                        cnt++;
                   }
               }
           }
           if(cnt<=k)
           {
               ans = max;
               high = mid-1;
           }
           else
            low = mid+1;
       }
       return ans;
    }
}