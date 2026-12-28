// Last updated: 12/28/2026, 10:07:49 AM
1class Solution {
2    public int subarraySum(int[] nums, int k) {
3//         int count=0;
4//         int sum = 0;
5//         for(int i=0;i<nums.length;i++){
6//             sum+=nums[i];
7//             if(sum==k){
8//                 count++;
9//                 sum=0;
10//             }
11//         }
12//         return count;
13
14            int count = 0;
15            for(int i=0;i<nums.length;i++){
16                int sum = 0;
17                for(int j=i;j<nums.length;j++){
18                    sum=sum+nums[j];
19                    if(sum==k)
20                        count++;
21                }
22            }
23            return count;
24    }
25}
26
27
28