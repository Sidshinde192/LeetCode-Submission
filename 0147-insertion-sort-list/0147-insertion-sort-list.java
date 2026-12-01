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
    public ListNode insertionSortList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }

        ListNode temp = head.next;
        ListNode tail = head;
        while(temp!= null){
            if(tail.val <= temp.val){
                tail = temp;
                temp = temp.next;
                continue;
            }
            tail.next = temp.next;
            ListNode prev = null;
            ListNode t1 = head;

            while(t1 != tail.next){
                if(t1.val >= temp.val){
                    break;
                }
                prev = t1;
                t1 = t1.next;
            }
            if(prev == null){
                temp.next = head;
                head = temp;
            }
            else{
                temp.next = prev.next;
                prev.next = temp;
            }
            temp = tail.next;
        }
        return head;
    }
}