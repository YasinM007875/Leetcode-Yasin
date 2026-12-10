// Last updated: 12/10/2026, 9:54:22 AM
1class Solution {
2    public boolean isPalindrome(String s) {
3        int left = 0;
4        int right = s.length()-1;
5        while(left<right){
6            if(!Character.isLetterOrDigit(s.charAt(left)))
7            left++;
8            else if(!Character.isLetterOrDigit(s.charAt(right)))
9            right--;
10            else{
11                if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
12                    return false;
13                }
14                left++;
15                right--;                   
16            }
17        }
18        return true;
19    }
20}