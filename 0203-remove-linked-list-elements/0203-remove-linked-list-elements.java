class Solution {
    public ListNode removeElements(ListNode head, int val) {
        while(head != null && head.val == val) {
    head = head.next;
}
        if(head==null){
            return null;
        }

        // ListNode dummy = new ListNode(0);
        // dummy.next = head;

        ListNode curr = head;

        while(curr.next != null) {

            if(curr.next.val == val) {
                curr.next = curr.next.next;
            }
            else {
                curr = curr.next;
            }
        }

        return head;
    }
}