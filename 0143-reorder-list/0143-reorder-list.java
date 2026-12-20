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
    public void reorderList(ListNode head) {
       ListNode slow =head;
       ListNode fast = head;
       ListNode first = head;
       ListNode dummy = first;
      
       ListNode temp  = head;

       while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
       }

        ListNode last = slow.next;
        slow.next= null;
       ListNode prev =null;
       ListNode curr = last;
       while(curr!=null){
        ListNode front = curr.next;
        curr.next = prev;
        prev = curr;
        curr = front;
       }

       while(first !=null && prev !=null){
       ListNode firstnext = first.next;
       ListNode secondnext = prev.next;

       first.next = prev;
       prev.next = firstnext;
       first = firstnext;
       prev = secondnext;
       }
    }
}