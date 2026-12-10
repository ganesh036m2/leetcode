/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode fastpointer=head;
        ListNode slowpointer=head;
        while(fastpointer!=null && fastpointer.next!=null)
        {
            fastpointer=fastpointer.next.next;
            slowpointer=slowpointer.next;
            if(fastpointer==slowpointer)
            {
                return true;
            }
        }
        return false;
    }
}