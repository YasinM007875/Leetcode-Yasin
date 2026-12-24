// Last updated: 12/24/2026, 2:22:26 PM
1class Solution {
2    public int findKthLargest(int[] nums, int k) {
3//         Arrays.sort(nums);
4//         return nums[nums.length-k];
5           PriorityQueue<Integer> pq = new PriorityQueue<>();
6           for(int n:nums){
7                pq.add(n);
8           if(pq.size()>k)
9                pq.poll();
10           }
11           return pq.peek();    
12    }
13}
14
15
16