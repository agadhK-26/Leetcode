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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode curr = head;
        int size = 0;
        while(curr!=null){
            curr = curr.next;
            size++;
        }
        if(size==n){
            return head.next;
        }
        int i=1;
        int idx = size-n;
        ListNode prev = head;
        while(i<idx){
            prev = prev.next;
            i++;

        }
        prev.next= prev.next.next;
        return head;
    }
}