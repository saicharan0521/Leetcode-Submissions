class Solution {
    public boolean checkSubarraySum(int[] arr, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        int cnt = 0;
        map.put(0,1);
        for(int i=0;i<arr.length;i++)
        {
            sum+=arr[i];
            int rem = sum%k;
            if(sum%k==0&&i+1>1)
                return true;
           if(map.containsKey(rem) && i - map.get(rem) >= 2)
                return true;
            map.putIfAbsent(sum%k,i);
            
        }
        return false;
    }
}