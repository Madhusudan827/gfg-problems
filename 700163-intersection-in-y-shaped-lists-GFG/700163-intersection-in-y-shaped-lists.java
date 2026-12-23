/* Structure of a Linked List node
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}*/

class Solution {
    public static int size(Node head){
        Node temp=head;
        int sz=0;
        while(temp!=null){
            sz++;
            temp=temp.next;
        }
        return sz;
    }
    public Node intersectPoint(Node head1, Node head2) {
        if(head1==null || head2==null){
            return null;
        }
        int sizeA=size(head1);
        int sizeB=size(head2);
        
        int max=Math.max(sizeA,sizeB);
        if(max==sizeA){
            int diff=sizeA-sizeB;
            Node tempA=head1;
            while(tempA!=null && diff>0){
                diff--;
                tempA=tempA.next;
            }
            head1=tempA;
        }else{
             int diff=sizeB-sizeA;
            Node tempB=head2;
            while(tempB!=null && diff>0){
                diff--;
                tempB=tempB.next;
            }
            head2=tempB;
        }
        Node tempA=head1;
        Node tempB=head2;
        
        while(tempA!=null && tempB!=null){
            if(tempA==tempB){
                return tempA;
            }
            tempA=tempA.next;
            tempB=tempB.next;
        }
         
         return null;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna