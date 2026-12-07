// Last updated: 12/7/2026, 2:02:04 PM
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3        int max = 0;
4        for(int i=0;i<s.length();i++){
5            String temp = "";
6            for(int j=i;j<s.length();j++){
7                if(temp.contains(s.valueOf(s.charAt(j))))
8                break;
9                temp=temp+s.charAt(j);
10                max = Math.max(max,temp.length());
11            }
12        }
13        return max;
14    }
15}