// Last updated: 12/18/2026, 11:41:04 AM
1class Solution {
2    public int[][] construct2DArray(int[] original, int m, int n) {
3        if(m*n != original.length)
4            return new int[0][0];
5        int[][] res = new int[m][n];
6        for(int i=0;i<original.length;i++){
7            res[i/n][i%n] = original[i];
8        }    
9        return res;
10    }
11}