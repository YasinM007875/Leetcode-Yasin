// Last updated: 12/14/2026, 11:16:09 AM
1class Solution {
2    public boolean isSubsequence(String s, String t) {
3        int i = 0;
4        int j = 0;
5        while(i<s.length() && j<t.length()){
6            if(s.charAt(i)==t.charAt(j))
7                i++;
8            j++;    
9        }
10        return i==s.length();
11    }
12}