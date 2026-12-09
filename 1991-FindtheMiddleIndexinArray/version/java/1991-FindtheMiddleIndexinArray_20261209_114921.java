// Last updated: 12/9/2026, 11:49:21 AM
1class Solution {
2    public int findMiddleIndex(int[] nums) {
3        int total = 0;
4        int left = 0;
5        for(int i=0;i<nums.length;i++){
6            total+=nums[i];
7        }
8        for(int i=0;i<nums.length;i++){
9            int right = total - left - nums[i];
10            if(left==right)
11                return i;
12            left+=nums[i];    
13        }
14        return -1;
15    }
16}