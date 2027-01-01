public class addTwoNumbers {
    /**
     * Adds two numbers represented by linked lists in reverse-digit order.
     *
     * @param l1 first number
     * @param l2 second number
     * @return the sum as a reverse-digit linked list
     */
    public ListNode addTwoNumberss(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        
        int carry = 0;
        
        while (l1 != null || l2 != null || carry != 0) {
            
            int sum = carry;
            
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }
            
            current.next = new ListNode(sum % 10);
            current = current.next;
            
            carry = sum / 10;
        }
        
        return dummy.next;
    }
}
