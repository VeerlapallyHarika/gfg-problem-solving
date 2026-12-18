/* Structure of a Doubly Linked List Node
class Node {
    int data;
    Node next;
    Node prev;

    Node(int val) {
        data = val;
        next = prev = null;
    }
}*/

class Solution {
    public Node delPos(Node head, int k) {
        // code here
       if(head==null) return null;
       if(k==1){
           head=head.next;
           if(head!=null) head.prev=null;
           return head;
       }
       Node temp=head;
       int c=1;
       while(temp!=null && c<k){
           temp=temp.next;
           c++;
       }
           if(temp==null) return head;
           if(temp.prev!=null) temp.prev.next=temp.next;
           if(temp.next!=null) temp.next.prev=temp.prev;
       return head;
    }
}