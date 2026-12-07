// Last updated: 12/7/2026, 11:15:59 AM
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3        int res[] = new int[2];
4        Map<Integer,Integer> m = new HashMap<>();
5        for(int i=0;i<nums.length;i++){
6            int x = target - nums[i];
7            if(m.containsKey(x)){
8                res[1] = m.get(x);
9                res[0] = i;
10                return res;
11            }
12            m.put(nums[i],i);
13        }
14        return res;
15    }
16}