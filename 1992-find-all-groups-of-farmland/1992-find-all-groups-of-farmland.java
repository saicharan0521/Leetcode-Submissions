class Solution {
    List<Integer> lst;
    class Pair
    {
        int i;
        int j;
        Pair(int i,int j)
        {
            this.i = i;
            this.j = j;
        }
    }
    void bfs(int i,int j,int[][] land)
    {
        lst.add(i);
        lst.add(j);
        int p1=0,p2=0;
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(i,j));
        while(!q.isEmpty())
        {
            p1 = q.peek().i;
            p2 = q.peek().j;
            q.poll();
            land[p1][p2] = 0;
            if(p1-1 >= 0 && land[p1-1][p2] == 1)
            {
                q.offer(new Pair(p1-1, p2));
                land[p1-1][p2] = 0;
            }

            // Down
            if(p1+1 < land.length && land[p1+1][p2] == 1)
            {
                q.offer(new Pair(p1+1, p2));
                land[p1+1][p2] = 0;
            }

            // Left
            if(p2-1 >= 0 && land[p1][p2-1] == 1)
            {
                q.offer(new Pair(p1, p2-1));
                land[p1][p2-1] = 0;
            }

            // Right
            if(p2+1 < land[0].length && land[p1][p2+1] == 1)
            {
                q.offer(new Pair(p1, p2+1));
                land[p1][p2+1] = 0;
            }
        }

        lst.add(p1);
        lst.add(p2);
    }
    public int[][] findFarmland(int[][] land) 
    {
        lst = new ArrayList<>();   
        List<List<Integer>> wrap = new ArrayList<>();
        for(int i=0;i<land.length;i++)
        {
            for(int j=0;j<land[0].length;j++)
            {
                if(land[i][j]==1)
                {
                    lst = new ArrayList<>();
                    bfs(i,j,land);
                    wrap.add(lst);
                }
            }
        }
        int[][] res = new int[wrap.size()][4];
        for(int i=0;i<wrap.size();i++)
        {
            for(int j=0;j<4;j++)
            {
                res[i][j] = wrap.get(i).get(j);
            }
        }
        return res;
    }
}