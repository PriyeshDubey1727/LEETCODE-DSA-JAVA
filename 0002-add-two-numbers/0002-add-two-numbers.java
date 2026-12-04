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
        // Dummy node to simplify creating the result linked list
        ListNode dummy = new ListNode(0);
        // curr points to the last node of the result list
        ListNode curr = dummy;
        // Initially, there is no carry
        int carry = 0;
        // Continue while either list has nodes or a carry remains
        while (l1 != null || l2 != null || carry != 0) {
            // Start the sum with the previous carry
            int sum = carry;
            // Add the current digit of l1, if available
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next; // Move to the next node
            }
            // Add the current digit of l2, if available
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next; // Move to the next node
            }
            // Calculate the carry for the next addition
            carry = sum / 10;
            // Extract the digit to store in the current node
            int digit = sum % 10;
            // Create a new node containing the calculated digit
            curr.next = new ListNode(digit);
            // Move curr to the newly created node
            curr = curr.next;
        }
        // Return the actual result list, skipping the dummy node
        return dummy.next;
    }
}
