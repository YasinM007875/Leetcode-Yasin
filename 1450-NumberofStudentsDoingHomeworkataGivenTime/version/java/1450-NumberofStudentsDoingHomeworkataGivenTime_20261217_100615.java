// Last updated: 12/17/2026, 10:06:15 AM
1class Solution {
2    public int busyStudent(int[] startTime, int[] endTime, int queryTime) {
3        int count=0;
4        //for(int i=0;i<endTime.length;i++){
5            for(int j=0;j<endTime.length;j++){
6                if(startTime[j]<= queryTime && queryTime<=endTime[j])
7                    count++;
8            }
9        //}
10        return count;
11    }
12}