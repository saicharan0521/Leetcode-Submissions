class Solution {
    int[][] res;
    int j;
    // List<List<Integer>> path;
    public int[][] validArrangement(int[][] pairs) 
    {
        res = new int[pairs.length][2];
        j = 0;
        // path = new ArrayList<>();
        Map<Integer,Stack<Integer>> map = new HashMap<>();
        Map<Integer,Integer> in = new HashMap<>();
        Map<Integer,Integer> out = new HashMap<>();
        int start = -1;
        for(int i=0;i<pairs.length;i++)
        {
            map.putIfAbsent(pairs[i][0],new Stack<>());
            map.get(pairs[i][0]).push(pairs[i][1]);     
            out.put(pairs[i][0],out.getOrDefault(pairs[i][0],0)+1);
            in.put(pairs[i][1],in.getOrDefault(pairs[i][1],0)+1);
        }    

        for(int node:out.keySet())
        {
            if(out.get(node)-in.getOrDefault(node,0)==1)
            {
                start = node;
                break;
            }
        }
        if(start==-1)
        {
            start = pairs[0][0];
        }
        dfs(map,start);
        for(int i=0;i<res.length/2;i++)
        {
            int[] temp = res[i];
            res[i] = res[res.length-i-1];
            res[res.length-i-1] = temp;
        }
        return res;
    }

    void dfs(Map<Integer,Stack<Integer>> map,int node)
    {
        while(map.get(node)!=null&&!map.get(node).isEmpty())
        {
            int val = map.get(node).pop();
            dfs(map,val);
            if(j<res.length)
            {
                res[j++] = new int[]{node,val};
            }
        }
    }
}