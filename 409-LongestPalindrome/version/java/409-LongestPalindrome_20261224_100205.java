// Last updated: 12/24/2026, 10:02:05 AM
1
2class Solution {
3    public int longestPalindrome(String s) {
4        int[] arr = new int[128];
5        int count = 0;
6
7        for(int i = 0; i < s.length(); i++) {
8            char ch = s.charAt(i);
9            arr[ch]++;
10
11            if(arr[ch] % 2 == 0) {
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