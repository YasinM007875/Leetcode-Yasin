// Last updated: 12/24/2026, 11:11:21 AM
1// class Solution {
2//     public int lengthOfLongestSubstring(String s) {
3//         int max = 0;
4//         for(int i=0;i<s.length();i++){
5//             String temp = "";
6//             for(int j=i;j<s.length();j++){
7//                 if(temp.contains(s.valueOf(s.charAt(j))))
8//                 break;
9//                 temp=temp+s.charAt(j);
10//                 max = Math.max(max,temp.length());
11//             }
12//         }
13//         return max;
14//     }
15// }
16
17class Solution {
18    public int lengthOfLongestSubstring(String s) {
19        int left = 0, max = 0;
20        int[] arr = new int[128];
21
22        for(int right = 0; right < s.length(); right++) {
23            char ch = s.charAt(right);
24
25            while(arr[ch] > 0) {
26                arr[s.charAt(left)]--;
27                left++;
28            }
29
30            arr[ch]++;
31            max = Math.max(max, right - left + 1);
32        }
33
34        return max;
35    }
36}