// Last updated: 12/21/2026, 3:13:59 PM
1// class Solution {
2//     public List<List<Integer>> subsets(int[] nums) {
3//         List<List<Integer>> result = new ArrayList<>();
4//         backtrack(nums, 0, new ArrayList<>(), result);
5//         return result;
6//     }
7
8//     private void backtrack(int[] nums, int index,
9//                            List<Integer> current,
10//                            List<List<Integer>> result) {
11
12//         result.add(new ArrayList<>(current));
13
14//         for (int i = index; i < nums.length; i++) {
15//             current.add(nums[i]);
16//             backtrack(nums, i + 1, current, result);
17//             current.remove(current.size() - 1);
18//         }
19//     }
20// }
21class Solution {
22    public List<List<Integer>> subsets(int[] nums) {
23
24        List<List<Integer>> result = new ArrayList<>();
25        result.add(new ArrayList<>());
26
27        for(int num : nums) {
28
29            int size = result.size();
30
31            for(int j = 0; j < size; j++) {
32
33                List<Integer> temp =
34                    new ArrayList<>(result.get(j));
35
36                temp.add(num);
37                result.add(temp);
38            }
39        }
40
41        return result;
42    }
43}