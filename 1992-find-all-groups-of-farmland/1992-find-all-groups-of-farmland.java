class Solution {
    public int[][] findFarmland(int[][] land) {
        int n=land.length;
        int m=land[0].length;
        List<int[]> res=new ArrayList<>();
        boolean[][] visited=new boolean[n][m];
        int t=0;
        for(int r=0;r<n;r++){
            for(int c=0;c<m;c++){
                if(!visited[r][c] && land[r][c]==1){
                    int r1=r;
                    int c1=c;
                    while(r1+1<n && land[r1+1][c1]==1)
                        r1++;
                    while(c1+1<m && land[r1][c1+1]==1)
                        c1++;
                        for(int i=r;i<=r1;i++)
                            for(int j=c;j<=c1;j++)
                                visited[i][j]=true;
                    res.add(new int[]{r,c,r1,c1});
                    c=c1;
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}