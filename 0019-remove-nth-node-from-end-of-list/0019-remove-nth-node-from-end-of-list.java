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
    public static int size(ListNode head){
        ListNode temp=head;
        int sz=0;
        while(temp!=null){
            sz++;
            temp=temp.next;
        }
        return sz;
    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null || head.next==null){
            return null;
        }
        int sz=size(head);

        if(n==sz){
            head=head.next;
            return head;
        }
        int count=1;
        ListNode curr=head;
        while(curr!=null && count<sz-n){
            count++;
            curr=curr.next;
        }
        ListNode Next=curr.next;
          curr.next=Next.next;
          return head;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna