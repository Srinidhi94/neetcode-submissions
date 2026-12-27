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
        // Find middle
        ListNode slow = head;
        ListNode fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second part of the list
        ListNode secondList = slow.next;
        ListNode prev = slow.next = null;
        
        while (secondList != null) {
            ListNode after = secondList.next;
            secondList.next = prev;
            prev = secondList;
            secondList = after;
        }

        // Merge the 2 half lists
        ListNode firstHead = head;
        ListNode secondHead = prev;

        while (secondHead != null) {
            ListNode temp1 = firstHead.next;
            ListNode temp2 = secondHead.next;

            firstHead.next = secondHead;
            secondHead.next = temp1;

            firstHead = temp1;
            secondHead = temp2;
        }
    }
}
