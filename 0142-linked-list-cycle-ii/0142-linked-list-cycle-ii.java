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
    public ListNode detectCycle(ListNode head) {
        ListNode fastpointer=head;
        ListNode slowpointer=head;
        int cnt=0;
        while(fastpointer!=null && fastpointer.next!=null)
        {
            cnt++;
            fastpointer=fastpointer.next.next;
            slowpointer=slowpointer.next;
            if(fastpointer==slowpointer)
            {
                break;
            }
        }
        if(fastpointer==null || fastpointer.next==null)
        {
            return null;
        }
        while(slowpointer!=head)
        {
            slowpointer=slowpointer.next;
            head=head.next;
        }
        return head;
    }
}