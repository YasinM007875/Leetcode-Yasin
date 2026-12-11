// Last updated: 12/11/2026, 11:23:55 AM
1class Solution {
2    public String gcdOfStrings(String str1, String str2) {
3        if(!(str1+str2).equals(str2+str1))
4            return "";
5        int gcd = gcd(str1.length(),str2.length());
6        return str1.substring(0,gcd);
7    }    
8        public int gcd(int a,int b){
9            while(b!=0){
10                int temp = b;
11                b = a%b;
12                a = temp;
13            }
14            return a;
15        }    
16}