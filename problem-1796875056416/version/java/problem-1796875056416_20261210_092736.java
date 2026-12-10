// Last updated: 12/10/2026, 9:27:36 AM
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        if(s.length() != t.length())
4            return false;
5        char[] a = s.toCharArray();
6        char[] b = t.toCharArray();
7        Arrays.sort(a);
8        Arrays.sort(b);
9       return Arrays.equals(a,b); 
10
11    }
12}