// Last updated: 12/23/2026, 11:41:40 AM
1class Solution {
2    public List<Integer> findSubstring(String s, String[] words) {
3        List<Integer> ans = new ArrayList<>();
4        int len = words[0].length();
5        int n = words.length;
6
7        Map<String, Integer> map = new HashMap<>();
8        for(String w : words)
9            map.put(w, map.getOrDefault(w, 0) + 1);
10
11        for(int i = 0; i < len; i++) {
12            int left = i, count = 0;
13            Map<String, Integer> seen = new HashMap<>();
14
15            for(int right = i; right + len <= s.length(); right += len) {
16                String w = s.substring(right, right + len);
17
18                if(!map.containsKey(w)) {
19                    seen.clear();
20                    count = 0;
21                    left = right + len;
22                    continue;
23                }
24
25                seen.put(w, seen.getOrDefault(w, 0) + 1);
26                count++;
27
28                while(seen.get(w) > map.get(w)) {
29                    String x = s.substring(left, left + len);
30                    seen.put(x, seen.get(x) - 1);
31                    left += len;
32                    count--;
33                }
34
35                if(count == n) {
36                    ans.add(left);
37                    String x = s.substring(left, left + len);
38                    seen.put(x, seen.get(x) - 1);
39                    left += len;
40                    count--;
41                }
42            }
43        }
44        return ans;
45    }
46}