class Solution {
    public List<List<Integer>> twoSum(int[] nums,int indx, List<List<Integer>> res)
    {
        HashSet<Integer> set = new HashSet<>();
        int tar = -nums[indx];
        for(int i=indx+1;i<nums.length;i++)
        {
            int rem = tar-nums[i];
            if(!set.isEmpty()&&set.contains(rem))
            {
               List<Integer> lst = new ArrayList<>();
                lst.add(nums[indx]);
                lst.add(rem);
                lst.add(nums[i]);
                Collections.sort(lst);
                res.add(lst);
            }
            set.add(nums[i]);
        }
        return res;
    }
    public List<List<Integer>> threeSum(int[] nums) 
    {
        List<List<Integer>> res = new ArrayList<>();
        HashSet<List<Integer>> set = new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            List<List<Integer>> temp = new ArrayList<>();
            twoSum(nums, i, temp);

            for(List<Integer> lst : temp)
            {
                if(set.add(lst))
                    res.add(lst);
            }
        } 
        return res;   
    }
}