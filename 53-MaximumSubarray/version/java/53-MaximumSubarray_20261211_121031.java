// Last updated: 12/11/2026, 12:10:31 PM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int Sum = 0;
4        int Max = nums[0];
5        for(int i=0;i<nums.length;i++){
6            Sum+=nums[i];
7            if(Sum>Max)
8                Max = Sum;
9            if(Sum<0)
10                Sum=0;    
11        }
12        return Max;
13    }
14}