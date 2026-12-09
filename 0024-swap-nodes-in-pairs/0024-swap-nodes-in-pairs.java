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
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode point = dummy;

        while(point.next != null && point.next.next != null){
            ListNode swipe1 = point.next;
            ListNode swipe2 = point.next.next;

            swipe1.next = swipe2.next;
            swipe2.next = swipe1;
            point.next = swipe2;

            point = swipe1;
        }

        return dummy.next;
    }
}