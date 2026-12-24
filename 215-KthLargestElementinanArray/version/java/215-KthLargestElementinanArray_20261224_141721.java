// Last updated: 12/24/2026, 2:17:21 PM
1// class Solution {
2//     public int findKthLargest(int[] nums, int k) {
3//         Arrays.sort(nums);
4//         return nums[nums.length-k];
5//     }
6// }
7// class Solution {
8//     public int findKthLargest(int[] nums, int k) {
9//         int max = 0;
10//         for(int i = 0; i < k; i++) {
11//             max = Integer.MIN_VALUE;
12//             int index = -1;
13
14//             for(int j = 0; j < nums.length; j++) {
15//                 if(nums[j] > max) {
16//                     max = nums[j];
17//                     index = j;
18//                 }
19//             }
20//             nums[index] = Integer.MIN_VALUE;
21//         }
22//         return max;
23//     }
24// }
25import java.util.*;
26
27class Solution {
28    public int findKthLargest(int[] nums, int k) {
29        PriorityQueue<Integer> pq = new PriorityQueue<>();
30
31        for(int n : nums) {
32            pq.add(n);
33
34            if(pq.size() > k) {
35                pq.poll();
36            }
37        }
38        return pq.peek();
39    }
40}