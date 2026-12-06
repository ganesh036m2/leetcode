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
    public ListNode middleNode(ListNode head) {
        int cnt=0;
        ListNode cur=head;
        while(cur!=null)
        {
            cnt++;
            cur=cur.next;
        }
        int ans=(int)Math.floor(cnt/2);
        ListNode cur1=head;
        int cnt2=0;
        ListNode fans=head;
        while(cur1!=null)
        {
            cnt2++;
            if(cnt2<=ans)
            {
            cur1=cur1.next;
            }
            else
            {
                fans=cur1;
                break;
            }
        }
        return fans;
    }
}