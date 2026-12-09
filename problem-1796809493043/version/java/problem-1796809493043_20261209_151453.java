// Last updated: 12/9/2026, 3:14:53 PM
1class Solution {
2    public int minStartValue(int[] nums) {
3        int min = 0;
4        int sum = 0;
5        for(int i=0;i<nums.length;i++){
6            sum=sum+nums[i];
7            if(sum<min)
8                min = sum;
9        }
10        int ans = 1 - min;
11        return ans;
12    }
13}