// Last updated: 12/9/2026, 1:51:13 PM
1class Solution {
2    public int maximumPopulation(int[][] logs) {
3        int max = 0;
4        int ans = 0;
5        for(int i=1950;i<2050;i++){
6            int count  = 0;
7            for(int j=0;j<logs.length;j++){
8                if(logs[j][0]<=i && i<logs[j][1])
9                    count++;
10            }
11            if(count>max){
12                max=count;
13                ans=i;
14            }
15        }
16        return ans;
17    }
18}