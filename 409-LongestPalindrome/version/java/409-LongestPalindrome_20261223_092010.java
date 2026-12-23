// Last updated: 12/23/2026, 9:20:10 AM
1
2class Solution {
3    public int longestPalindrome(String s) {
4        HashMap<Character, Integer> map = new HashMap<>();
5
6        int count = 0;
7
8        for(char ch : s.toCharArray()) {
9            map.put(ch, map.getOrDefault(ch, 0) + 1);
10
11            if(map.get(ch) % 2 == 0) {
12                count += 2;
13            }
14        }
15
16        if(count < s.length()) {
17            count++;
18        }
19
20        return count;
21    }
22}
23