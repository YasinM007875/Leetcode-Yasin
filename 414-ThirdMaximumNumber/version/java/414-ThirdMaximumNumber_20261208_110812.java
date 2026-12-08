// Last updated: 12/8/2026, 11:08:12 AM
1import java.util.Arrays;
2class Solution {
3    public int thirdMax(int[] nums) {
4        int count = 1;
5        Arrays.sort(nums);
6        int max = nums[nums.length-1];
7        for(int i=nums.length-2;i>=0;i--){
8            if(nums[i]!=nums[i+1])
9                count++;
10            if(count==3)
11            max = nums[i];
12        }
13        return max;
14    }
15}