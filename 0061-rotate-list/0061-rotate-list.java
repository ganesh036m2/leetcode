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
    public ListNode rotateRight(ListNode head, int k) {
        int cnt=0;
        ListNode cur=head;
        while(cur!=null)
        {
            cnt++;
            cur=cur.next;
        }
        if(cnt==0)
        {
            return null;
        }
        if(cnt==k)
        {
            return head;
        }
        k=k%cnt;
        if(k==0)
        {
            return head;
        }
        int l=cnt-k;
        LinkedList <ListNode> sp=new LinkedList<>();
        LinkedList <ListNode> fp=new LinkedList<>();
        ListNode a=head;
        int cnt2=0;
        while(a!=null)
        {
           cnt2++;
           if(cnt2<=l)
           {
             sp.add(a);
           }
           else
           {
             fp.add(a);
           }
           a=a.next;
        }
         ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        for (ListNode node : fp) {
            tail.next = node;
            tail = tail.next;
        }
        for (ListNode node : sp) {
            tail.next=node;
            tail=tail.next;
        }
        tail.next = null;

        return dummy.next; 

    }
}