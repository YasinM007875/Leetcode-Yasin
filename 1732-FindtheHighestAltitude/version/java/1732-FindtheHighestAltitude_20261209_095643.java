// Last updated: 12/9/2026, 9:56:43 AM
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int max = 0;
4        int total = 0;
5        for(int i=0;i<gain.length;i++ ){
6            total += gain[i];
7            if(total>max)
8            max = total;
9        }
10        return max;
11    }
12}