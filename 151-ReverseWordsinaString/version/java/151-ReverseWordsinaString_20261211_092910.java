// Last updated: 12/11/2026, 9:29:10 AM
1class Solution {
2    public String reverseWords(String s) {
3        String[] words = s.trim().split("\\s+");
4        StringBuilder res = new StringBuilder();
5        for(int i=words.length-1;i>=0;i--){
6            res.append(words[i]);
7            if(i!=0)
8                res.append(" ");
9        } 
10        return res.toString();
11    }
12}