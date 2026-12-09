// Last updated: 12/9/2026, 11:43:07 AM
1class Solution {
2    public int maxScore(String s) {
3        int max = 0;
4        for(int i=1;i<s.length();i++){
5            int left = 0;
6            int right = 0;
7            for(int j=0;j<i;j++){
8                if(s.charAt(j)=='0')
9                    left++;
10            }
11            for(int j=i;j<s.length();j++){
12                if(s.charAt(j)=='1')
13                    right++;
14            }
15            max = Math.max(max,left+right);
16        }
17        return max;
18    }
19}