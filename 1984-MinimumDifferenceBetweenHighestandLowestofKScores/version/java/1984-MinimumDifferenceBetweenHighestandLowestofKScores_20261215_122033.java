// Last updated: 12/15/2026, 12:20:33 PM
1class Solution {
2    public int minimumDifference(int[] nums, int k) {
3        int min = Integer.MAX_VALUE;
4        Arrays.sort(nums);
5        for(int i=0;i<=nums.length-k;i++){
6            int diff = nums[i+k-1]-nums[i];
7            min = Math.min(min,diff);
8        }
9        return min;
10    }
11}