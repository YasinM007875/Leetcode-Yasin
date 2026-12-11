// Last updated: 12/11/2026, 9:49:57 AM
1class Solution {
2    public boolean rotateString(String s, String goal) {
3        if(s.length() != goal.length())
4            return false;
5        String doubled = s+s;
6        return doubled.contains(goal);   
7    }
8}