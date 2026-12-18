// Last updated: 12/18/2026, 12:03:11 PM
1class Solution {
2    public int[][] largestLocal(int[][] grid) {
3        int n = grid.length;
4        int res[][] = new int[n-2][n-2];
5        for(int i=0;i<n-2;i++){
6            for(int j=0;j<n-2;j++){
7                int max = Integer.MIN_VALUE;
8                for(int x=i;x<i+3;x++){
9                    for(int y=j;y<j+3;y++){
10                        max = Math.max(max,grid[x][y]);
11                    }
12                }
13                res[i][j]=max;
14            }
15        }
16        return res;
17    }
18}