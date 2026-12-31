class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        final var dummyHead = new ListNode(-1);
        var prev = dummyHead;
        var left = head;
        var right = left;
        var i = 1;
        
        while (right != null) {
            if (i < k) {
                right = right.next;
                i += 1;
                continue;
            }

            reverse(left, right, prev);
            prev = left;
            left = left.next;
            right = left;
            i = 1;
        }


        return dummyHead.next;
    }

    private void reverse(final ListNode l, final ListNode r, final ListNode prevTail) {
        final var targetStop = r.next;
        var curr = l;
        var prev = targetStop;

        while (curr != targetStop) {
            final var tmpNext = curr.next;
            curr.next = prev;
            prev = curr;
            curr = tmpNext;
        }

        prevTail.next = r;
    }
}
