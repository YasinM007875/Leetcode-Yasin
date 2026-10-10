// Last updated: 10/10/2026, 9:47:41 AM
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public ListNode rotateRight(ListNode head, int k) {
13        if(head == null || head.next == null || k == 0)
14        return head;
15        int n = 1;
16        ListNode tail = head;
17        while(tail.next != null){
18            tail = tail.next;
19            n++;
20        }
21        k = k%n;
22        if(k==0)
23            return head;
24        tail.next = head;
25        int steps = n-k;
26        ListNode newTail = tail;
27        while(steps>0){
28            newTail = newTail.next;
29            steps--;
30        }   
31        ListNode newHead = newTail.next;
32        newTail.next = null;
33        return newHead;     
34        
35    }
36}