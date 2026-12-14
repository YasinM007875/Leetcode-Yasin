// Last updated: 12/14/2026, 2:54:55 PM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        if(nums.length<=2)
4            return nums.length;
5        int k = 2;
6        for(int i=2;i<nums.length;i++){
7            if(nums[i]!=nums[k-2]){
8                nums[k]=nums[i];
9                k++;
10            }
11        }  
12        return k;  
13    }
14}