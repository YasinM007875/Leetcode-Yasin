// Last updated: 12/8/2026, 2:50:20 PM
1class Solution {
2    public int[] productExceptSelf(int[] nums) {
3        int n = nums.length;
4        int[] ans = new int[n];
5        int prefix = 1;
6        for(int i=0;i<n;i++){
7            ans[i] = prefix;
8            prefix = prefix * nums[i];
9        }
10        int suffix = 1;
11        for(int i=n-1;i>=0;i--){
12            ans[i] = ans[i] * suffix;
13            suffix = suffix * nums[i];
14        }
15        return ans;
16    }
17}