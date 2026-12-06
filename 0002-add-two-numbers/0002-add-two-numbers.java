/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode l3 = new ListNode(-1);
        ListNode curr = l3;
        int c=0;
        while(l1!=null || l2!= null){
            int t=0,t1=0;
            if(l1!=null) t = l1.val; else t=0;
            if(l2!=null) t1 = l2.val; else  t1=0;
            int value = (t+t1+c);
            ListNode car = new ListNode(value%10); 
           curr.next = car;
           curr = curr.next;
          if(l1!=null) l1 = l1.next;
          if(l2!=null) l2 = l2.next;
           if(value>9) c=1;
           else c=0;
        }
        if(c==1){
             ListNode car = new ListNode(1);
               curr.next = car;
           curr = curr.next;
        }
        return l3.next;
    }
}