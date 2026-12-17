// Last updated: 12/17/2026, 1:59:05 PM
1class Solution {
2    public int minimumRecolors(String blocks, int k) {
3        int count = 0;
4        for(int i=0;i<k;i++){
5            if(blocks.charAt(i)=='W')
6                count++;
7        }
8        int min = count;
9        for(int i=k;i<blocks.length();i++){
10            if(blocks.charAt(i-k)=='W')
11                count--;
12            if(blocks.charAt(i)=='W')
13                count++;
14            min = Math.min(min,count);        
15        }
16        return min;
17    }
18}