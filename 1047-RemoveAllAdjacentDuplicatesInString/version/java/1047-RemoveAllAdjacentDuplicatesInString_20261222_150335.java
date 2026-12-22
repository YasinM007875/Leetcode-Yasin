// Last updated: 12/22/2026, 3:03:35 PM
1class Solution {
2    public String removeDuplicates(String s) {
3        Stack<Character> st = new Stack<>();
4        for(char ch : s.toCharArray())
5        if(!st.isEmpty() && st.peek()==ch)
6            st.pop();
7        else{
8            st.push(ch);
9        }    
10        StringBuilder ans = new StringBuilder();
11        for(char ch : st)
12            ans.append(ch);
13        return ans.toString();    
14    }
15}