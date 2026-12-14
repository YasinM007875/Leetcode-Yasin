// Last updated: 12/14/2026, 11:43:15 AM
1class Solution {
2    public int[] sortArrayByParity(int[] nums) {
3       int left = 0;
4       int right = nums.length-1;
5       while(left<right){
6        if(nums[left]%2==0)
7            left++;
8        else if(nums[right]%2==1)
9            right--;
10        else{
11            int temp = nums[left];
12            nums[left] = nums[right];
13            nums[right] = temp;
14        }        
15       }
16       return nums;
17    }   
18}