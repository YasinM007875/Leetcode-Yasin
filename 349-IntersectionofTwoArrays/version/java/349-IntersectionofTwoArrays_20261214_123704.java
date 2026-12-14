// Last updated: 12/14/2026, 12:37:04 PM
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        HashSet<Integer> set = new HashSet<>();
4        HashSet<Integer> result = new HashSet<>(); 
5        for(int num:nums1){
6            set.add(num);
7        }
8        for(int num:nums2){
9            if(set.contains(num))
10                result.add(num);
11        }
12        int[] ans = new int[result.size()];
13        int i=0;
14        for(int num:result){
15            ans[i++]=num;
16        }
17        return ans;
18    }
19}