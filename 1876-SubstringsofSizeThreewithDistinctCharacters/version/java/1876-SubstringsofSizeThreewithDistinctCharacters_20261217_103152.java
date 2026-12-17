// Last updated: 12/17/2026, 10:31:52 AM
1class Solution {
2    public int countGoodSubstrings(String s) {
3        //char[] arr = s.tocharArray();
4        int count = 0;
5        for(int i=0;i<s.length()-2;i++){
6            if(s.charAt(i) != s.charAt(i+1) && s.charAt(i+1)!=s.charAt(i+2) 
7               && s.charAt(i)!= s.charAt(i+2))
8                count++;
9        }
10        return count;
11    }
12}