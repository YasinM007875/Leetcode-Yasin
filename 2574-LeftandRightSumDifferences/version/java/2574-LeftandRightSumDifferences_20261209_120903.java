// Last updated: 12/9/2026, 12:09:03 PM
1class Solution {
2    public int[] leftRightDifference(int[] nums) {
3        int[] ans = new int[nums.length];
4        for(int i=0;i<nums.length;i++){
5            int left = 0;
6            int right = 0;
7            for(int j=0;j<i;j++){
8                left += nums[j];
9            }
10            for(int j=i+1;j<nums.length;j++){
11                right += nums[j];
12            }
13            ans[i] = Math.abs(left-right);
14        }
15        return ans;
16    }
17}