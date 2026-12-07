
import java.util.*;
import java.math.*;

class Solution {
    public String reverse(String s) {
        String ans = "";
        for(int i = s.length()-1; i >= 0; i--) {
            ans += s.charAt(i);
        }
        return ans;
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        String a = "";
        String b = "";

        ListNode cur1 = l1;
        while(cur1 != null) {
            a += cur1.val;
            cur1 = cur1.next;
        }

        ListNode cur2 = l2;
        while(cur2 != null) {
            b += cur2.val;
            cur2 = cur2.next;
        }

        String a1 = reverse(a);
        String b1 = reverse(b);

        BigInteger num1 = new BigInteger(a1);
        BigInteger num2 = new BigInteger(b1);

        BigInteger ans = num1.add(num2);

        String an = ans.toString();
        String fans = reverse(an);

        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        for(int i = 0; i < fans.length(); i++) {
            temp.next = new ListNode(fans.charAt(i) - '0');
            temp = temp.next;
        }

        return dummy.next;
    }
}
