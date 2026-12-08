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
    public int size(ListNode head){
        int sz=0;
        ListNode temp=head;
        while(temp!=null){
            sz++;
            temp=temp.next;
        }
        return sz;
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
         int sz1=size(list1);
          int sz2=size(list2);
          if(sz1==0 && sz2!=0){
              return list2;
          }else if(sz1!=0 && sz2==0){
            return list1;
          }
          System.out.println(sz1+"  "+sz2);
          ListNode tHead;
          if(list1==null && list2==null){
            return list1;
          }
          if(list1.val<=list2.val){
              tHead=list1;
              list1=list1.next;

          }else{
            tHead=list2;
             list2=list2.next;
          }
          ListNode temp=tHead;
          while(list1!=null && list2!=null){
               if(list1.val<list2.val){
                  temp.next=list1;
                  list1=list1.next;
               }else{
                   temp.next=list2;
                  list2=list2.next;
               }
               temp=temp.next;
          }

          while(list1!=null){
            temp.next=list1;
              list1=list1.next;
              temp=temp.next;
          }
           while(list2!=null){
            temp.next=list2;
              list2=list2.next;
              temp=temp.next;
          }
           return tHead;

        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna