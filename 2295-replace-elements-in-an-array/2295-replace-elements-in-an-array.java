class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],i);
        }

        for(int i=0;i<operations.length;i++)
        {
            int val = map.get(operations[i][0]);
            map.remove(operations[i][0]);
            map.put(operations[i][1],val);
        }
        for(int x:map.keySet())
        {
            int i = map.get(x);
            nums[i] = x;
        }
        return nums;
    }
}