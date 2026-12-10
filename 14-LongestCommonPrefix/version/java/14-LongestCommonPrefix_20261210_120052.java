// Last updated: 12/10/2026, 12:00:52 PM
1class Solution {
2    public String longestCommonPrefix(String[] strs) {
3        String s = strs[0];
4        for(int i=0;i<s.length();i++){
5            char ch = s.charAt(i);
6            for(int j=1;j<strs.length;j++){
7                if(i>= strs[j].length() || strs[j].charAt(i) != ch)
8                    return s.substring(0,i);
9            }
10        }
11        return s;
12    }
13}