/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    public int getKthFromLast(Node head, int k) {
     int sz=0;
     Node temp=head;
     while(temp!=null){
         temp=temp.next;
         sz++;
     }
     if(sz<k){
         return -1;
     }
      int access=sz-k;
      temp=head;
      int i=1;
      while(temp!=null && i<=access){
          i++;
          temp=temp.next;
      }
      return temp.data;
      
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna