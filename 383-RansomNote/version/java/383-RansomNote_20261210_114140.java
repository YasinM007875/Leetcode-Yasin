// Last updated: 12/10/2026, 11:41:40 AM
1class Solution {
2    public boolean canConstruct(String ransomNote, String magazine) {
3        int[] freq = new int[26];
4        for(int i=0;i<magazine.length();i++){
5            freq[magazine.charAt(i)-'a']++;
6        }
7        for(int i=0;i<ransomNote.length();i++){
8            freq[ransomNote.charAt(i)-'a']--;
9            if(freq[ransomNote.charAt(i)-'a']<0)
10                return false;
11        }
12        return true;
13    }
14}