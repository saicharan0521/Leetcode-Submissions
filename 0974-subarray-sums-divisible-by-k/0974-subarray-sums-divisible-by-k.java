class Solution {
    public int subarraysDivByK(int[] arr, int k) {
        int sum = 0;
        int cnt = 0;
        int i = 0;
        Map<Integer,Integer> map = new HashMap<>();
        // map.put(0,1);
        for(i=0;i<arr.length;i++)
        {
            sum+=arr[i];
            int rem = ((sum%k)+k)%k;
           if(rem==0&&map.getOrDefault(rem,-1)==-1)
           {
                cnt+=1;
                map.put(0,1);
           }
           else if(rem==0)
           {
                map.put(0,map.get(0)+1);
                cnt+=map.get(0);
           }
           else
           {
                cnt+=map.getOrDefault(rem,0);
                map.put(rem,map.getOrDefault(rem,0)+1);
           }
        }
        return cnt;
    }
}