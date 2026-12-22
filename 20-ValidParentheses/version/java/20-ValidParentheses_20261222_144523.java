// Last updated: 12/22/2026, 2:45:23 PM
1class Solution {
2    public boolean isValid(String s) {
3        Stack<Character> st = new Stack<>();
4        for(char ch : s.toCharArray()){
5            if(ch=='(' || ch=='{' || ch=='[')
6                st.push(ch);
7            else{
8                if(st.isEmpty())
9                    return false;
10                char top = st.pop();
11                if(ch==')' && top!='(') 
12                    return false;
13                else if(ch=='}' && top!='{')
14                    return false;
15                else if(ch==']' && top!='[')
16                    return false;           
17            }    
18
19        }
20        return st.isEmpty();
21    }
22}