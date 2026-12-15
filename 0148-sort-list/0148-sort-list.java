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
    public ListNode getMiddle(ListNode head){
        ListNode fast = head.next;
        ListNode slow = head;
        while(fast!=null&& fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public ListNode merge(ListNode list1, ListNode list2){
        ListNode mergedll = new ListNode(-1);
        ListNode temp = mergedll;
        while(list1!=null&&list2!=null){
            if(list1.val<=list2.val){
                temp.next = list1;
                list1 = list1.next;
                temp = temp.next;
            }
            else{
                temp.next = list2;
                list2 = list2.next;
                temp = temp.next;

            }
        }
        if(list1!=null){
            temp.next = list1;

        }
        else{
            temp.next = list2;

        }
        return mergedll.next;
    }
    public ListNode sortList(ListNode head) {
    if(head==null || head.next==null){
        return head;
    }
        ListNode mid = getMiddle(head);
        ListNode righthead = mid.next;
        mid.next = null;
        ListNode newLeftHead = sortList(head);
        ListNode newRightHead = sortList(righthead);
        return merge(newLeftHead, newRightHead );
    }
}