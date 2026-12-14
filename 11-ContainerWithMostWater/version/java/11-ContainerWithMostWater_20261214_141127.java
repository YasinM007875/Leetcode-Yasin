// Last updated: 12/14/2026, 2:11:27 PM
1class Solution {
2    public int maxArea(int[] height) {
3        int left = 0;
4        int right = height.length-1;
5        int Maxarea = 0;
6        while(left<right){
7            int width = right-left;
8            int heights = Math.min(height[left],height[right]);
9            int area = width*heights;
10            Maxarea = Math.max(Maxarea,area);
11            if(height[left]<height[right])
12                left++;
13            else
14                right--;    
15        }
16        return Maxarea;
17    }    
18}