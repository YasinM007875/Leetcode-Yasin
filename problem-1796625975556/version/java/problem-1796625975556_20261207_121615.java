// Last updated: 12/7/2026, 12:16:15 PM
1// class Solution {
2//     public int maxProfit(int[] prices) {
3//         int min=prices[0];
4//         int max = 0;
5//         int l=0;
6//         for(int i=0;i<prices.length-1;i++){
7//             if(prices[i] < min){
8//                 min = prices[i];
9//                 l=i; 
10//             }      
11//         }
12//         for(int i=l+1;i<prices.length;i++){
13//             if(prices[i] > max)
14//                 max=prices[i];
15//         }
16//         int res=max-min;
17//         if(res<0)
18//             return 0;
19//         else 
20//             return res;    
21//     }
22// }
23
24
25class Solution {
26    public int maxProfit(int[] prices) {
27        int min = prices[0];
28        int max = 0;
29
30        for(int i = 1; i < prices.length; i++) {
31            if(prices[i] < min) {
32                min = prices[i];
33            }
34
35            int profit = prices[i] - min;
36
37            if(profit > max) {
38                max = profit;
39            }
40        }
41
42        return max;
43    }
44}