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
    public ListNode removeElements(ListNode head, int val) {
       

       
        while( head!=null && head.val==val ){
            head=head.next;
        }
        if(head==null)
         return null;

        ListNode prev=head;
         ListNode curr=head;
         
        while(curr!=null){
            if(curr.val==val && curr.next!=null){
              prev.next=curr.next;
                curr=curr.next;
            }else if(curr.val==val && curr.next==null){
                prev.next=null;
                curr=curr.next;
            }else{
                prev=curr;
                curr=curr.next;

            }
               

            


        }
        return head;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna