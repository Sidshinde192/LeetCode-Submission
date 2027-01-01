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
    public ListNode frequenciesOfElements(ListNode head) {
        List<Integer> list = new ArrayList<>();
        ListNode newhead = head;

        while(newhead != null){
            list.add(newhead.val);
            newhead = newhead.next;
        }

        Map<Integer, Integer> map = new HashMap<>();

        for(int i =0; i< list.size();i++){
            int num = list.get(i);
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        ListNode ans = new ListNode(0);
        ListNode dummy = ans;

        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            int key = entry.getKey();
            int val = entry.getValue();
            dummy.next = new ListNode(val);
            dummy = dummy.next;
        }
        return ans.next;
    }
}