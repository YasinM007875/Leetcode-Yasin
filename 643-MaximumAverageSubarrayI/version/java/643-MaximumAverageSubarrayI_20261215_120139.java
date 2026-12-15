// Last updated: 12/15/2026, 12:01:39 PM
1class Solution {
2    public double findMaxAverage(int[] nums, int k) {
3        double sum = 0;
4        for(int i=0;i<k;i++){
5            sum=sum+nums[i];
6        }
7        double max = sum;
8        for(int i=k;i<nums.length;i++){
9            sum+=nums[i]-nums[i-k];
10            max=Math.max(max,sum);
11        }
12        return max/k;
13    }
14}