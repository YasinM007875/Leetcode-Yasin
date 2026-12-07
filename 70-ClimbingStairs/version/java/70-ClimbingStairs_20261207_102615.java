// Last updated: 12/7/2026, 10:26:15 AM
1class Solution {
2    public int climbStairs(int n) {
3        if(n==1 || n==2){
4            return n;
5        }
6        int a=1,b=2,res=0;
7        for(int i=3;i<=n;i++){
8            res=a+b;
9            a=b;
10            b=res;
11        }
12        return res;
13    }
14}