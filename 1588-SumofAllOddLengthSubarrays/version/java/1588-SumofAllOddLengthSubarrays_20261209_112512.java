// Last updated: 12/9/2026, 11:25:12 AM
1class Solution {
2    public int sumOddLengthSubarrays(int[] arr) {
3        int total = 0;
4        for(int i=0;i<arr.length;i++){
5            for(int j=i;j<arr.length;j=j+2){
6                for(int k=i;k<=j;k++){
7                    total = total+arr[k];
8                }
9            }
10        }
11        return total;
12    }
13}