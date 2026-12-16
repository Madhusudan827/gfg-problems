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
    public static ListNode findMid(ListNode head){
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public void reorderList(ListNode head) {
        ListNode mid=findMid(head);
        ListNode curr=mid.next;
        ListNode prev=null;
        ListNode next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        mid.next=null;
        ListNode right=head;
        ListNode left=prev;
        ListNode rtemp;
        ListNode ltemp;
        while(right!=null && left!=null){
        rtemp=right.next;
        ltemp=left.next;
        right.next=left;
        left.next=rtemp;
        right=rtemp;
        left=ltemp;




        }
       while(left!=null){
        right.next=left;
        left=left.next;

        right=right.next;
       }
       
      


    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna