// Last updated: 12/14/2026, 2:39:00 PM
1class Solution {
2    public ListNode removeNthFromEnd(ListNode head, int n) {
3        ListNode dummy  = new ListNode(0);
4        dummy.next = head;
5        ListNode slow = dummy;
6        ListNode fast = dummy;
7        for(int i=0;i<=n;i++){
8            fast = fast.next;
9        }
10        while(fast!=null){
11            slow = slow.next;
12            fast = fast.next;
13        }
14        slow.next = slow.next.next;
15        return dummy.next;
16        
17    }
18}