// Last updated: 12/9/2026, 2:59:04 PM
1class Solution {
2    public int maxProduct(int[] nums) {
3         int max = 0;
4         if(nums.length==1)
5         return nums[0];
6        for(int i=0;i<nums.length;i++){
7            int prdt = 1;
8            for(int j=i;j<nums.length;j++){
9                prdt*=nums[j];
10                if(prdt>max)
11                    max=prdt;
12            }
13        }
14        return max;
15    }
16}