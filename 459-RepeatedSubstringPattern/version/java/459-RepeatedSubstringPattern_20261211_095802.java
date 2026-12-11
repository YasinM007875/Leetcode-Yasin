// Last updated: 12/11/2026, 9:58:02 AM
1class Solution {
2    public boolean repeatedSubstringPattern(String s) {
3        String doubled = s+s;
4        String check = doubled.substring(1,doubled.length()-1);
5        return check.contains(s);
6    }
7}