class Solution {
    public ListNode swapPairs(ListNode head) {
        // Dummy node acts as a stable anchor before the head
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;

        // Ensure there are at least two nodes left to swap
        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = first.next;

            // Rewire pointers to swap the pair
            first.next = second.next;
            second.next = first;
            prev.next = second;

            // Move prev forward to the end of the swapped pair
            prev = first;
        }

        return dummy.next;
    }
}
