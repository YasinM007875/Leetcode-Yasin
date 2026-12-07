// Last updated: 12/7/2026, 10:19:08 AM
1// import java.util.*;
2// public class Solution{
3//     public static void main(String[] args){
4//         Scanner obj = new Scanner(System.in);
5//         int n = obj.nextInt();
6//         if(n==0){
7//             System.out.print(0);
8//             return;
9//         }
10//         int a=0;
11//         int b=1;
12//         int fib=0;
13//         for(int i=0;i<n;i++){
14//             fib=a+b;
15//             a=b;
16//             b=fib;
17//         }  
18//         if(n==1)
19//             System.out.print("1");
20//         else
21//             System.out.print(fib);    
22//     }
23// }
24class Solution {
25    public int fib(int n) {
26        if(n == 0 || n == 1) {
27            return n;
28        }
29
30        int a = 0, b = 1, fib = 0;
31
32        for(int i = 2; i <= n; i++) {
33            fib = a + b;
34            a = b;
35            b = fib;
36        }
37
38        return fib;
39    }
40}
41
42
43